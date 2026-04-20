package com.microservices.user_service.exception;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Objects;

@Data
@AllArgsConstructor
public class ApiError {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    
    public ApiError() {
		// TODO Auto-generated constructor stub
	}

	public ApiError(LocalDateTime timestamp, int status, String error, String message) {
		super();
		this.timestamp = timestamp;
		this.status = status;
		this.error = error;
		this.message = message;
	}

	@Override
	public String toString() {
		return "ApiError [timestamp=" + timestamp + ", status=" + status + ", error=" + error + ", message=" + message
				+ "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(error, message, status, timestamp);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ApiError other = (ApiError) obj;
		return Objects.equals(error, other.error) && Objects.equals(message, other.message) && status == other.status
				&& Objects.equals(timestamp, other.timestamp);
	}
    
    
    
}