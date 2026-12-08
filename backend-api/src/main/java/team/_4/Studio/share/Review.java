package team._4.Studio.share;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {
    @Id
    private Long id;

    @MapsId
    @OneToOne(optional = false)
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @Column(nullable = false)
    private int rating;

    @Column(nullable = false, length = 1000)
    private String comment;

    @Column(length = 1000)
    private String reply;

    protected Review() {}

    Review(Booking booking, int rating, String comment) {
        this.booking = booking;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getId() { return id; }
    public Booking getBooking() { return booking; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public String getReply() { return reply; }

    void setReply(String reply) {
        this.reply = reply;
    }
}
