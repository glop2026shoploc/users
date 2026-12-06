package com.glop.users.in.restapi.controller;

import com.glop.users.config.security.CustomUserDetails;
import com.glop.users.domain.port.in.ProfilePortIn;
import com.glop.users.in.restapi.mapper.UserMapper;
import com.glop.users.in.restapi.payload.user.UserInfoPayload;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {
    private final ProfilePortIn profilePortIn;
    private final UserMapper userMapper;

    @GetMapping("/me")
    public UserInfoPayload getMyProfile(@AuthenticationPrincipal CustomUserDetails me) {
        return userMapper.toUserInfo(profilePortIn.getUserInformation(me.getUserId()));
    }
}
