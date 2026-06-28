package com.razorpay.common.exception;

import lombok.Getter;

@SuppressWarnings("serial")
@Getter
public class ResourceNotFoundException extends RuntimeException{

    private final String resourceName;
    private final Object identifier;

    public String getResourceName() {
		return resourceName;
	}

	public Object getIdentifier() {
		return identifier;
	}

	public ResourceNotFoundException(String resourceName, Object identifier) {
        super(resourceName +" not found: "+ identifier);
        this.resourceName = resourceName;
        this.identifier = identifier;
    }
}
