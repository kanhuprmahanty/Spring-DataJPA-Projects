package com.kpm.entitymapping.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Arrays;

@Entity
@Table(
    name = "students",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_student_email", columnNames = "email_address")
    },
    indexes = {
        @Index(name = "idx_student_name", columnList = "student_name")
    }
)
public class Student {

    @Id
    // IDENTITY is convenient for this H2 example. Other strategies include AUTO,
    // SEQUENCE (database sequence required) and TABLE.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name", nullable = false, length = 100)
    private String name;

    @Column(name = "email_address", nullable = false, length = 150)
    private String email;

    @Column(name = "age")
    private Integer age;

    @Enumerated(EnumType.STRING)
    @Column(name = "student_status", nullable = false, length = 20)
    private StudentStatus status = StudentStatus.ACTIVE;

    @Embedded
    private Address address;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "street",
            column = @Column(name = "permanent_street", length = 120)),
        @AttributeOverride(name = "city",
            column = @Column(name = "permanent_city", length = 80)),
        @AttributeOverride(name = "postalCode",
            column = @Column(name = "permanent_postal_code", length = 12))
    })
    private Address permanentAddress;

    @Lob
    @Column(name = "biography")
    private String biography;

    // Not stored in the database.
    @Transient
    private String profileNote;

    // Prefer LocalDate/LocalDateTime for modern Java applications.
    @Column(name = "enrollment_date")
    private LocalDate enrollmentDate;

    @Lob
    @Column(name = "profile_image")
    private byte[] profileImage;

    public Student() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Address getPermanentAddress() { return permanentAddress; }
    public void setPermanentAddress(Address permanentAddress) { this.permanentAddress = permanentAddress; }
    public String getBiography() { return biography; }
    public void setBiography(String biography) { this.biography = biography; }
    public String getProfileNote() { return profileNote; }
    public void setProfileNote(String profileNote) { this.profileNote = profileNote; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public byte[] getProfileImage() { return profileImage; }
    public void setProfileImage(byte[] profileImage) { this.profileImage = profileImage; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', email='" + email
                + "', status=" + status + ", address=" + address
                + ", profileImageBytes=" + (profileImage == null ? 0 : profileImage.length)
                + ", biographyLength=" + (biography == null ? 0 : biography.length())
                + ", transientProfileNote='" + profileNote + "'}";
    }
}
