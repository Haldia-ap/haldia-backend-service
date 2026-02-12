package com.haldia.common.exceptionHandler;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DateFormatException extends RuntimeException{
 String message;

}
