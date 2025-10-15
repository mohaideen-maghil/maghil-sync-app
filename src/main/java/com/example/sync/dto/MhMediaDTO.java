package com.example.sync.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MhMediaDTO {

    private String id;
    private String entityType;
    private String entityId;
    private String fileName;
    private String mimeType;
    private String tag;
    private String sortOrder;
    private java.util.Date createdTime;
    private java.util.Date modifiedTime;

}
