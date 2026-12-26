package gr.kourkouta.workspacebooking.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
    @Table(name = "organizations")
    @Getter
    @Setter
    @NoArgsConstructor
    public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "vat_number", nullable = false, unique = true, length = 20)
    private String vatNumber;

    @Column(name = "monthly_hours_quota", nullable = false)
    private Integer monthlyHoursQuota;

    @Column(nullable = false)
    private boolean active = true;
}
