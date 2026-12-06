package com.glop.users.out.randomuser.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.net.URL;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserImageResponse {
    List<Result> results;


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Result {
        private PictureResponse picture;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class PictureResponse {
            URL large;
            URL medium;
            URL thumbnail;
        }
    }
}
