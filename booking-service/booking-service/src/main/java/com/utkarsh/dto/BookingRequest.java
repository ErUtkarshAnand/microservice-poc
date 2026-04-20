package com.utkarsh.dto;

import java.util.Objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest {

    @NotNull(message = "UserId is required")
    private Long userId;

    @NotBlank(message = "Property name is required")
    private String propertyName;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getPropertyName() {
		return propertyName;
	}

	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	@Override
	public int hashCode() {
		return Objects.hash(propertyName, userId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BookingRequest other = (BookingRequest) obj;
		return Objects.equals(propertyName, other.propertyName) && Objects.equals(userId, other.userId);
	}

	@Override
	public String toString() {
		return "BookingRequest [userId=" + userId + ", propertyName=" + propertyName + "]";
	}

	public BookingRequest(@NotNull(message = "UserId is required") Long userId,
			@NotBlank(message = "Property name is required") String propertyName) {
		super();
		this.userId = userId;
		this.propertyName = propertyName;
	}
    
    
}