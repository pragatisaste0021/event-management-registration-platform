package com.addon.eventplatform.service;

import com.addon.eventplatform.dto.OrganizationLoginRequest;
import com.addon.eventplatform.dto.OrganizationLoginResponse;
import com.addon.eventplatform.dto.OrganizationProfileResponse;
import com.addon.eventplatform.dto.OrganizationSignupRequest;
import com.addon.eventplatform.dto.OrganizationSignupResponse;

public interface OrganizationService {

    OrganizationSignupResponse registerOrganization(OrganizationSignupRequest organization);

    OrganizationLoginResponse loginOrganization(OrganizationLoginRequest request);

    OrganizationProfileResponse getOrganizationProfile(String email);

}
