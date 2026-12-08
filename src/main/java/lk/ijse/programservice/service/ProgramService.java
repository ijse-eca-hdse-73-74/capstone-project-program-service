package lk.ijse.programservice.service;

import lk.ijse.programservice.dto.ProgramDto;

import java.util.List;

public interface ProgramService {

    ProgramDto createProgram(ProgramDto dto);

    ProgramDto getProgram(String programId);

    List<ProgramDto> getAllPrograms();

    ProgramDto updateProgram(String programId, ProgramDto dto);

    void deleteProgram(String programId);
}
