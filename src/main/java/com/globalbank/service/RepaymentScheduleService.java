package com.globalbank.service;

import com.globalbank.controller.RepaymentScheduleRequest;
import com.globalbank.model.RepaymentSchedule;
import java.util.List;

public interface RepaymentScheduleService {
  RepaymentSchedule create(RepaymentScheduleRequest request);

  RepaymentSchedule find(String id);

  List<RepaymentSchedule> findAll();

  RepaymentSchedule update(String id, RepaymentScheduleRequest request);
}
