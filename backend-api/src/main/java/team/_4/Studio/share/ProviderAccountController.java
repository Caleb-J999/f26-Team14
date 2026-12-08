package team._4.Studio.share;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/provider")
public class ProviderAccountController {
    private final ProviderService providers;
    private final ServiceRepository listings;

    public ProviderAccountController(ProviderService providers, ServiceRepository listings) {
        this.providers = providers;
        this.listings = listings;
    }

    @InitBinder("provider")
    void bindProfile(WebDataBinder binder) {
        binder.setAllowedFields("firstName", "lastName", "email", "phone", "bio", "profileImageUrl");
    }

    @GetMapping("/signup")
    String signup(Model model) {
        model.addAttribute("provider", new Provider());
        return "provider-profile";
    }

    @PostMapping("/signup")
    String register(@Valid @ModelAttribute("provider") Provider provider, BindingResult result,
                    @RequestParam(defaultValue = "") String password, Model model) {
        if (!result.hasErrors()) {
            try {
                providers.register(provider, password);
                return "redirect:/provider/login";
            } catch (IllegalArgumentException exception) {
                model.addAttribute("error", exception.getMessage());
            } catch (DataIntegrityViolationException exception) {
                model.addAttribute("error", "That provider email is already in use.");
            }
        }
        model.addAttribute("errors", result.getAllErrors());
        return "provider-profile";
    }

    @GetMapping("/login")
    String login() {
        return "provider-login";
    }

    @PostMapping("/login")
    String authenticate(@RequestParam String email, @RequestParam String password,
                        HttpServletRequest request, Model model) {
        var provider = providers.authenticate(email, password);
        if (provider.isEmpty()) {
            model.addAttribute("error", "Invalid email or password.");
            return "provider-login";
        }
        request.getSession().invalidate();
        request.getSession().setAttribute("providerId", provider.get().getProviderId());
        return "redirect:/provider/dashboard";
    }

    @GetMapping("/profile")
    String profile(@SessionAttribute Long providerId, Model model) {
        model.addAttribute("editing", true);
        model.addAttribute("provider", providers.getProviderById(providerId).orElseThrow());
        return "provider-profile";
    }

    @PostMapping("/profile")
    String update(@SessionAttribute Long providerId,
                  @Valid @ModelAttribute("provider") Provider provider, BindingResult result,
                  Model model) {
        if (!result.hasErrors()) {
            try {
                providers.updateProvider(providerId, provider);
                return "redirect:/provider/profile?saved";
            } catch (DataIntegrityViolationException exception) {
                model.addAttribute("error", "That provider email is already in use.");
            }
        }
        model.addAttribute("editing", true);
        model.addAttribute("errors", result.getAllErrors());
        return "provider-profile";
    }

    @PostMapping("/profile/remove")
    String remove(@SessionAttribute Long providerId, HttpServletRequest request) {
        providers.deactivate(providerId, listings);
        request.getSession().invalidate();
        return "redirect:/";
    }
}
