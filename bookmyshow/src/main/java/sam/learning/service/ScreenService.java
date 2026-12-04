package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.model.Screen;
import sam.learning.repository.ScreenRepository;

@Service
@AllArgsConstructor
public class ScreenService {

    private ScreenRepository screenRepository;

    public Screen getScreenInternal(Long screenId) {
        return screenRepository.findById(screenId).orElse(null);
    }



}
