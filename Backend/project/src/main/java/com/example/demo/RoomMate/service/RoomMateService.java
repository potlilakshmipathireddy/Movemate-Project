package com.example.demo.RoomMate.service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextHolderThreadLocalAccessor;
import org.springframework.stereotype.Service;

import com.example.demo.RoomMate.dto.RoomMateRequest;
import com.example.demo.RoomMate.dto.RoomMateResponse;
import com.example.demo.RoomMate.entity.Roommate;
import com.example.demo.RoomMate.enums.FoodPreference;
import com.example.demo.RoomMate.enums.Gender;
import com.example.demo.RoomMate.enums.Occupation;
import com.example.demo.RoomMate.repository.RoomMateRepository;
import com.example.demo.entity.UserInfo;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.UnauthorizedException;
import com.example.demo.repository.UserInfoRepository;

@Service 
public class RoomMateService {
	public final RoomMateRepository roomMateRepository ;
	private final UserInfoRepository userRepository;
	
	@Autowired
	public RoomMateService(RoomMateRepository roomMateRepository ,UserInfoRepository userRepository)
	{
		this.roomMateRepository=roomMateRepository ;
		this.userRepository=userRepository;
		
	}
	public RoomMateResponse addRoommate(RoomMateRequest request) {

	    String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();

	    UserInfo user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    Roommate roommate = new Roommate();

	    roommate.setFullName(request.getFullName());
	    roommate.setAge(request.getAge());
	    roommate.setGender(request.getGender());
	    roommate.setOccupation(request.getOccupation());
	    roommate.setCompanyOrCollege(request.getCompanyOrCollege());
	    roommate.setCity(request.getCity());
	    roommate.setArea(request.getArea());
	    roommate.setBudget(request.getBudget());
	    roommate.setMoveInDate(request.getMoveInDate());
	    roommate.setPhoneNumber(request.getPhoneNumber());
	    roommate.setAbout(request.getAbout());
	    roommate.setFoodPreference(request.getFoodPreference());
	    roommate.setSmoking(request.isSmoking());
	    roommate.setDrinking(request.isDrinking());
	    roommate.setPets(request.isPets());
	    roommate.setSleepSchedule(request.getSleepSchedule());
	    roommate.setCleanliness(request.getCleanliness());
	    roommate.setProfileImage(request.getProfileImage());

	    roommate.setUser(user);

	    Roommate saved = roomMateRepository.save(roommate);

	    return mapToResponse(saved);
	}

	public RoomMateResponse updateRoommate(Long id, RoomMateRequest request) {

	    String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();

	    UserInfo user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    Roommate roommate = roomMateRepository.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Roommate not found"));

	    if (roommate.getUser().getId() != user.getId()) {
	        throw new UnauthorizedException(
	                "You are not authorized to update this roommate profile.");
	    }
	    roommate.setFullName(request.getFullName());
	    roommate.setAge(request.getAge());
	    roommate.setGender(request.getGender());
	    roommate.setOccupation(request.getOccupation());
	    roommate.setCompanyOrCollege(request.getCompanyOrCollege());
	    roommate.setCity(request.getCity());
	    roommate.setArea(request.getArea());
	    roommate.setBudget(request.getBudget());
	    roommate.setMoveInDate(request.getMoveInDate());
	    roommate.setPhoneNumber(request.getPhoneNumber());
	    roommate.setAbout(request.getAbout());
	    roommate.setFoodPreference(request.getFoodPreference());
	    roommate.setSmoking(request.isSmoking());
	    roommate.setDrinking(request.isDrinking());
	    roommate.setPets(request.isPets());
	    roommate.setSleepSchedule(request.getSleepSchedule());
	    roommate.setCleanliness(request.getCleanliness());
	    roommate.setProfileImage(request.getProfileImage());

	    Roommate updatedRoommate = roomMateRepository.save(roommate);

	    return mapToResponse(updatedRoommate);
	}
	private RoomMateResponse mapToResponse(Roommate roommate) {

	    RoomMateResponse response = new RoomMateResponse();

	    response.setId(roommate.getId());
	    response.setFullName(roommate.getFullName());
	    response.setAge(roommate.getAge());
	    response.setGender(roommate.getGender());
	    response.setOccupation(roommate.getOccupation());
	    response.setCompanyOrCollege(roommate.getCompanyOrCollege());
	    response.setCity(roommate.getCity());
	    response.setArea(roommate.getArea());
	    response.setBudget(roommate.getBudget());
	    response.setMoveInDate(roommate.getMoveInDate());
	    response.setPhoneNumber(roommate.getPhoneNumber());
	    response.setAbout(roommate.getAbout());
	    response.setFoodPreference(roommate.getFoodPreference());
	    response.setSmoking(roommate.isSmoking());
	    response.setDrinking(roommate.isDrinking());
	    response.setPets(roommate.isPets());
	    response.setSleepSchedule(roommate.getSleepSchedule());
	    response.setCleanliness(roommate.getCleanliness());
	    response.setProfileImage(roommate.getProfileImage());

	    response.setUserName(roommate.getUser().getName());
	    response.setUserEmail(roommate.getUser().getEmail());
	    response.setUserMobileNumber(roommate.getUser().getMobileNumber());

	    response.setCreatedAt(roommate.getCreatedAt());

	    return response;
	}
	public void deleteRoommate(Long id) {

	    String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();

	    UserInfo user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    Roommate roommate = roomMateRepository.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Roommate not found"));

	    if (roommate.getUser().getId() != user.getId()) {
	        throw new UnauthorizedException(
	                "You are not authorized to delete this roommate profile.");
	    }

	    roomMateRepository.delete(roommate);
	}
	public Page<RoomMateResponse> getAllRoommates(int page, int size) {

	    Pageable pageable = PageRequest.of(page, size);

	    Page<Roommate> roommates = roomMateRepository.findAll(pageable);

	    return roommates.map(this::mapToResponse);
	}
	public RoomMateResponse getRoommateById(Long id) {

	    Roommate roommate = roomMateRepository.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Roommate not found"));

	    return mapToResponse(roommate);
	}
	public List<RoomMateResponse> getMyRoommates() {

	    String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();

	    UserInfo user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    return roomMateRepository.findByUser(user)
	            .stream()
	            .map(this::mapToResponse)
	            .collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchByCity(String city) {

	    return roomMateRepository.findByCity(city)
	            .stream()
	            .map(this::mapToResponse)
	            .collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchByArea(String area) {

	    return roomMateRepository.findByAreaContainingIgnoreCase(area)
	            .stream()
	            .map(this::mapToResponse)
	            .collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchByGender(Gender gender) {

	    return roomMateRepository.findByGender(gender)
	            .stream()
	            .map(this::mapToResponse)
	            .collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchByOccupation(Occupation occupation) {

	    return roomMateRepository.findByOccupation(occupation)
	            .stream()
	            .map(this::mapToResponse)
	            .collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchByFoodPreference(FoodPreference foodPreference){
		return roomMateRepository.findByFoodPreference(foodPreference)
				.stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchByBudgetBetween(Double minBudget, Double maxBudget){
		return  roomMateRepository.findByBudgetBetween(minBudget, maxBudget)
				.stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	public  List<RoomMateResponse> searchByBudgetLessThan(Double budget){
		return roomMateRepository.findByBudgetLessThan(budget)
	  .stream()
	  .map(this::mapToResponse)
	  .collect(Collectors.toList());
	}
	public List<RoomMateResponse> SearchByBudgetGreaterThan(Double budget){
		return roomMateRepository.findByBudgetGreaterThan(budget)
				.stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	public List<RoomMateResponse> searchTop10ByOrderByCreatedAtDesc() {

	    return roomMateRepository.findTop10ByOrderByCreatedAtDesc()
	            .stream()
	            .map(this::mapToResponse)
	            .collect(Collectors.toList());
	}
	public long totalRoommates() {

	    return roomMateRepository.count();
	}
	public void deleteAllMyRoommates() {

	    String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();

	    UserInfo user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    List<Roommate> roommates = roomMateRepository.findByUser(user);

	    roomMateRepository.deleteAll(roommates);
	}
	public boolean exists(Long id) {

	    return roomMateRepository.existsById(id);
	}
	

}
