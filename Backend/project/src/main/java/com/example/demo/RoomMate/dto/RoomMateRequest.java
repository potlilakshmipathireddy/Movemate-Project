	package com.example.demo.RoomMate.dto;
	
	import java.time.LocalDate;
	
	import com.example.demo.RoomMate.enums.Cleanliness;
	import com.example.demo.RoomMate.enums.FoodPreference;
	import com.example.demo.RoomMate.enums.Gender;
	import com.example.demo.RoomMate.enums.Occupation;
	import com.example.demo.RoomMate.enums.SleepSchedule;
	
	import jakarta.validation.constraints.Max;
	import jakarta.validation.constraints.Min;
	import jakarta.validation.constraints.NotBlank;
	import jakarta.validation.constraints.NotNull;
	import jakarta.validation.constraints.Pattern;
	import jakarta.validation.constraints.Positive;
	
	public class RoomMateRequest {
	
	    @NotBlank(message = "Full Name is required")
	    private String fullName;
	
	    @NotNull(message = "Age is required")
	    @Min(value = 18, message = "Minimum age should be 18")
	    @Max(value = 100, message = "Maximum age should be 100")
	    private Integer age;
	
	    @NotNull(message = "Gender is required")
	    private Gender gender;
	
	    @NotNull(message = "Occupation is required")
	    private Occupation occupation;
	
	    @NotBlank(message = "Company/College is required")
	    private String companyOrCollege;
	
	    @NotBlank(message = "City is required")
	    private String city;
	
	    @NotBlank(message = "Area is required")
	    private String area;
	
	    @NotNull(message = "Budget is required")
	    @Positive(message = "Budget must be greater than zero")
	    private Double budget;
	
	    @NotNull(message = "Move In Date is required")
	    private LocalDate moveInDate;
	
	    @NotBlank(message = "Phone Number is required")
	    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid Mobile Number")
	    private String phoneNumber;
	
	    private String about;
	
	    @NotNull(message = "Food Preference is required")
	    private FoodPreference foodPreference;
	
	    private boolean smoking;
	
	    private boolean drinking;
	
	    private boolean pets;
	
	    @NotNull(message = "Sleep Schedule is required")
	    private SleepSchedule sleepSchedule;
	
	    @NotNull(message = "Cleanliness is required")
	    private Cleanliness cleanliness;
	
	    private String profileImage;
	
	    public RoomMateRequest() {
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
	
	}