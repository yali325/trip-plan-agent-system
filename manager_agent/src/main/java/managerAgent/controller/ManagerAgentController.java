package managerAgent.controller;

import data.PromptSchema;
import data.ResponseSchema;
import io.agentscope.core.ReActAgent;
import jakarta.annotation.Resource;
import managerAgent.agents.ManagerAgent;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ManagerAgentController {
    @Resource
    private ManagerAgent managerAgent;

    @RequestMapping(value = "/trip",
            produces = "application/json;charset=UTF-8",
            method = RequestMethod.POST)
    public ResponseSchema tripPlan(@RequestBody PromptSchema input){
        ReActAgent agent = managerAgent.getAgent();
        ResponseSchema response = managerAgent.run(input.getPrompt());
        return response;
    }
}
