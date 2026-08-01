package com.example.demo.RoomMate.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.demo.RoomMate.enums.Cleanliness;
import com.example.demo.RoomMate.enums.FoodPreference;
import com.example.demo.RoomMate.enums.Gender;
import com.example.demo.RoomMate.enums.Occupation;
import com.example.demo.RoomMate.enums.SleepSchedule;
import com.example.demo.entity.UserInfo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "roommates")
public class Roommate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private Integer age;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Occupation occupation;

    @Column(nullable = false)
    private String companyOrCollege;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String area;

    @Column(nullable = false)
    private Double budget;

    @Column(nullable = false)
    private LocalDate moveInDate;

    @Column(nullable = false,unique=true)
    private String phoneNumber;

    @Lob
    @Column(length = 1000)
    private String about;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FoodPreference foodPreference;

    @Column(nullable = false)
    private boolean smoking;

    @Column(nullable = false)
    private boolean drinking;

    @Column(nullable = false)
    private boolean pets;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SleepSchedule sleepSchedule;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Cleanliness cleanliness;

    
    private String profileImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserInfo user;

    @Column(nullable = false ,updatable = true)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Roommate() {
    }

	public Roommate(Long id, String fullName, Integer age, Gender gender, Occupation occupation,
			String companyOrCollege, String city, String area, Double budget, LocalDate moveInDate, String phoneNumber,
			String about, FoodPreference foodPreference, boolean smoking, boolean drinking, boolean pets,
			SleepSchedule sleepSchedule, Cleanliness cleanliness, String profileImage, UserInfo user,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.age = age;
		this.gender = gender;
		this.occupation = occupation;
		this.companyOrCollege = companyOrCollege;
		this.city = city;
		this.area = area;
		this.budget = budget;
		this.moveInDate = moveInDate;
		this.phoneNumber = phoneNumber;
		this.about = about;
		this.foodPreference = foodPreference;
		this.smoking = smoking;
		this.drinking = drinking;
		this.pets = pets;
		this.sleepSchedule = sleepSchedule;
		this.cleanliness = cleanliness;
		this.profileImage = profileImage;
		this.user = user;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Occupation getOccupation() {
		return occupation;
	}

	public void setOccupation(Occupation occupation) {
		this.occupation = occupation;
	}

	public String getCompanyOrCollege() {
		return companyOrCollege;
	}

	public void setCompanyOrCollege(String companyOrCollege) {
		this.companyOrCollege = companyOrCollege;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public Double getBudget() {
		return budget;
	}

	public void setBudget(Double budget) {
		this.budget = budget;
	}

	public LocalDate getMoveInDate() {
		return moveInDate;
	}

	public void setMoveInDate(LocalDate moveInDate) {
		this.moveInDate = moveInDate;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public FoodPreference getFoodPreference() {
		return foodPreference;
	}

	public void setFoodPreference(FoodPreference foodPreference) {
		this.foodPreference = foodPreference;
	}

	public boolean isSmoking() {
		return smoking;
	}

	public void setSmoking(boolean smoking) {
		this.smoking = smoking;
	}

	public boolean isDrinking() {
		return drinking;
	}

	public void setDrinking(boolean drinking) {
		this.drinking = drinking;
	}

	public boolean isPets() {
		return pets;
	}

	public void setPets(boolean pets) {
		this.pets = pets;
	}

	public SleepSchedule getSleepSchedule() {
		return sleepSchedule;
	}

	public void setSleepSchedule(SleepSchedule sleepSchedule) {
		this.sleepSchedule = sleepSchedule;
	}

	public Cleanliness getCleanliness() {
		return cleanliness;
	}

	public void setCleanliness(Cleanliness cleanliness) {
		this.cleanliness = cleanliness;
	}

	public String getProfileImage() {
		return profileImage;
	}

	public void setProfileImage(String profileImage) {
		this.profileImage = profileImage;
	}

	public UserInfo getUser() {
		return user;
	}

	public void setUser(UserInfo user) {
		this.user = user;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}

   