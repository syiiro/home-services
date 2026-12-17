package com.family.homeservice.chore;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChoreService {

    private final ChoreRepository choreRepository;

    public ChoreService(ChoreRepository choreRepository) {
        this.choreRepository = choreRepository;
    }

    @Transactional(readOnly = true)
    public List<Chore> listChores() {
        return choreRepository.findAllByOrderByStatusAscDueDateAscIdDesc();
    }

    @Transactional
    public Chore createChore(ChoreCreateRequest req, String actorUsername) {
        Chore chore = new Chore(req.getTitle(), req.getAssigneeLabel(), req.getDueDate(), actorUsername);
        return choreRepository.save(chore);
    }

    @Transactional
    public boolean toggleChoreStatus(Long id) {
        return choreRepository.findById(id)
                .map(chore -> {
                    chore.toggleStatus();
                    choreRepository.save(chore);
                    return true;
                })
                .orElse(false);
    }

    @Transactional
    public boolean deleteChore(Long id) {
        if (!choreRepository.existsById(id)) {
            return false;
        }
        choreRepository.deleteById(id);
        return true;
    }
}