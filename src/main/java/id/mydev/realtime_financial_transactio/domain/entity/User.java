package id.mydev.realtime_financial_transactio.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usrs", schema = "rft")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usrs_id", insertable = false, updatable = false, columnDefinition = "serial")
    private Integer userId;

    @Column(name = "usrs_uuid", insertable = false, updatable = false)
    @ColumnDefault("gen_random_uuid()")
    private String userUuid;

    @Column(name = "usrs_mail", nullable = false)
    private String userEmail;

    @Column(name = "usrs_username", nullable = false)
    private String userUsername;

    @Column(name = "usrs_password", nullable = false)
    private String userPassword;

    @Column(name = "usrs_role_id", nullable = false)
    private Integer userRoleId;

    @Column(name = "usrs_status", nullable = false)
    private Integer userStatus;

    @Column(name = "created_by", nullable = true)
    private Integer createdBy;

    @Column(name = "created_date", nullable = false)
    @ColumnDefault("now()")
    @JsonFormat(pattern = "yyyy-MM-dd HH24:mm:ss")
    private Date createdDate;

    @Column(name = "updated_by", nullable = true)
    @JsonFormat(pattern = "yyyy-MM-dd HH24:mm:ss")
    private Integer updatedBy;

    @Column(name = "updated_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH24:mm:ss")
    private Date updatedDate;

}
