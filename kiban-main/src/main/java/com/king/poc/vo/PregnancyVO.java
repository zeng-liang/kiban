package com.king.poc.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Data
public class PregnancyVO {

    @ApiModelProperty("末次月经")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate lastMenstruation;

    @ApiModelProperty("预产期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    @ApiModelProperty("怀孕周数")
    private String weeks;

    @ApiModelProperty("怀孕周数详情")
    private List<String> weeksDetail;

    @ApiModelProperty("怀孕天数")
    private Long days;

    @ApiModelProperty("距离生产天数")
    private Long dayUtilDelivery;
}
