package mvc.controller;

import java.sql.SQLException;

import lombok.extern.log4j.Log4j2;
import mvc.model.entities.Studio;
import mvc.model.forStudio.exceptions.StudioNotFoundException;
import mvc.model.forStudio.interfaces.StudioRepository;

@Log4j2
public class StudioService {

    private final StudioRepository repositoryStudio;

    public StudioService(StudioRepository repositoryStudio) {
        this.repositoryStudio = repositoryStudio;
    }

    private static String normalize(String name) {
        return name.trim().replaceAll("\\s+", " ").toUpperCase();
    }

    public OperationResult saveStudio(String name) {
        try {
            String clean = normalize(name);
            if (clean.isEmpty()) throw new IllegalArgumentException("Name is required!");

            int id = repositoryStudio.saveOne(clean);
            log.info("Studio saved: {} (ID {})", clean, id);
            return OperationResult.ok("successfully saved!");

        } catch (SQLException | RuntimeException e) {
            log.warn("studio not saved: {}", e.getMessage());
            return OperationResult.fail(e.getMessage());
        }
    }

    public Studio findOneById(String txtId) throws SQLException {
        int id = InputParser.parseId(txtId);
        return repositoryStudio.findOneById(id).orElseThrow(() -> new StudioNotFoundException(id));
    }

    public OperationResult updateStudioById(String txtId, String name) {
        try {
            int id = InputParser.parseId(txtId);
            String clean = normalize(name);
            if (id == 0 || clean.isEmpty()) throw new IllegalArgumentException("fill all fields!");

            repositoryStudio.updateNameById(id, clean);
            log.info("Studio ID {} updated to {}", id, clean);
            return OperationResult.ok("id successfully updated!");

        } catch (SQLException | RuntimeException e) {
            log.warn("studio ID not updated: {}", e.getMessage());
            return OperationResult.fail(e.getMessage());
        }
    }
}
