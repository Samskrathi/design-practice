package sam.learning.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sam.learning.dto.CreateShowRequest;
import sam.learning.model.Show;
import sam.learning.service.ShowService;

@RestController
@AllArgsConstructor
public class ShowController {

    private ShowService showService;

    @GetMapping("/show/{id}")
    public Show readShow(@PathVariable Long id) {
        return showService.getShow(id);
    }

    // CREATE SHOW API
    @PostMapping("/show")
    public Show createShow(@RequestBody CreateShowRequest request) {
        return showService.createShow(request);
    }



}
