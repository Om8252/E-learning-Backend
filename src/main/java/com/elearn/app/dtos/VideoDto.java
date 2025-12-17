package com.elearn.app.dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class VideoDto {

    private String videoId;

    private String title;


    private String desc;

    private String filepath;

    private String contentType;


}
