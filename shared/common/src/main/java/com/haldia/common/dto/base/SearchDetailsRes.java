package com.haldia.common.dto.base;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchDetailsRes<T> {
  private List<T> result;
  private Long totalCount;
}
