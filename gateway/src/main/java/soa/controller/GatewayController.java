
package soa.controller;

import java.util.Map;

import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import soa.service.GatewayService;

@RestController
@RequestMapping("gateway")
public class GatewayController {

    GatewayService GS;

    public GatewayController(GatewayService GS) {
        this.GS = GS;
    }

    private String extractOperation(
            HttpServletRequest request, String service) {

        String path = request.getRequestURI();

        String prefix = "/gateway/" + service + "/";

        return path.substring(prefix.length());
    }

    @GetMapping("{service}/**")
    public Object getService(
            @PathVariable String service,
            HttpServletRequest request) {

        String operation = extractOperation(request, service);

        return GS.invokeService(
                HttpMethod.GET, service, operation, null);
    }

    @PostMapping("{service}/**")
    public Object postService(
            @PathVariable String service,
            HttpServletRequest request,
            @RequestBody Map<String, Object> data) {

        String operation = extractOperation(request, service);

        return GS.invokeService(
                HttpMethod.POST, service, operation, data);
    }

    @PutMapping("{service}/{operation}/{id}")
    public Object putService(
            @PathVariable String service,
            @PathVariable String operation,
            @PathVariable Long id,
            @RequestBody Map<String, Object> data) {

        data.put("id", id);

        return GS.invokeService(
                HttpMethod.PUT,
                service,
                operation + "/" + id,
                data
        );
    }

    @DeleteMapping("{service}/{operation}/{id}")
    public Object deleteService(
            @PathVariable String service,
            @PathVariable String operation,
            @PathVariable Long id) {

        return GS.invokeService(
                HttpMethod.DELETE,
                service,
                operation + "/" + id,
                null
        );
    }
}
