package org.example;

import jakarta.validation.Valid;
import org.example.dto.request.MechanicRequest;
import org.example.dto.response.MechanicResponse;
import org.example.mapper.MechanicMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mechanics")
public class MechanicController {

    private final MechanicService mechanicService;
    private final MechanicMapper mechanicMapper;

    public MechanicController(
            MechanicService mechanicService,
            MechanicMapper mechanicMapper
    ) {
        this.mechanicService = mechanicService;
        this.mechanicMapper = mechanicMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MechanicResponse createMechanic(
            @Valid @RequestBody MechanicRequest request
    ) {
        Mechanic mechanic = mechanicMapper.toEntity(request);
        Mechanic savedMechanic = mechanicService.createMechanic(mechanic);

        return mechanicMapper.toResponse(savedMechanic);
    }

    @GetMapping("/{id}")
    public MechanicResponse getMechanic(@PathVariable Long id) {
        Mechanic mechanic = mechanicService.getMechanic(id);

        return mechanicMapper.toResponse(mechanic);
    }

    @GetMapping
    public List<MechanicResponse> getAllMechanics() {
        return mechanicService.getAllMechanics()
                .stream()
                .map(mechanicMapper::toResponse)
                .toList();
    }
}