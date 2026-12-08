package team._4.Studio.share;

import java.util.Objects;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
class ApiAccess implements HandlerInterceptor {
    private final BookingService bookings;
    private final StudioListingService listings;
    private final ProviderService providers;

    ApiAccess(BookingService bookings, StudioListingService listings, ProviderService providers) {
        this.bookings = bookings;
        this.listings = listings;
        this.providers = providers;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String[] path = request.getServletPath().split("/");
        if (path.length < 3) {
            return true;
        }

        String resource = path[2];
        boolean read = "GET".equals(request.getMethod()) || "HEAD".equals(request.getMethod());
        if (read && resource.equals("services")) {
            return true;
        }

        var session = request.getSession(false);
        Long customer = session == null ? null : (Long) session.getAttribute("customerId");
        Long provider = session == null ? null : (Long) session.getAttribute("providerId");
        if (provider != null && providers.getProviderById(provider)
                .filter(account -> Boolean.TRUE.equals(account.getIsActive())).isEmpty()) {
            provider = null;
        }

        if (customer == null && provider == null) {
            response.sendError(401, "Sign in first.");
            return false;
        }
        if (!read && !WebAccess.validToken(request, request.getHeader("X-Form-Token"))) {
            response.sendError(403, "A current form token is required.");
            return false;
        }

        Long id = null;
        if (path.length >= 4) {
            try {
                id = Long.valueOf(path[3]);
            } catch (NumberFormatException exception) {
                response.sendError(400, "Invalid record identifier.");
                return false;
            }
        }

        final Long owner = provider;
        boolean permitted = switch (resource) {
            case "customers" -> customer != null && (Objects.equals(customer, id) || (read && id == null));
            case "providers" -> owner != null && (Objects.equals(owner, id) || (read && id == null));
            case "services" -> owner != null && (id == null
                    ? owner.toString().equals(request.getParameter("providerId"))
                    : listings.getOwnedService(id, owner).isPresent());
            case "bookings" -> bookingAccess(id, customer, owner, read, request.getMethod());
            default -> false;
        };
        if (!permitted) {
            response.sendError(403, "You do not have access to this operation.");
        }
        return permitted;
    }

    private boolean bookingAccess(Long id, Long customer, Long provider, boolean read, String method) {
        if (id == null) {
            return read || ("POST".equals(method) && customer != null);
        }
        return bookings.getBookingById(id)
                .map(booking -> (read && Objects.equals(customer, booking.getCustomerId()))
                        || (provider != null &&
                            Objects.equals(provider, booking.getProvider().getProviderId())))
                .orElse(false);
    }
}
