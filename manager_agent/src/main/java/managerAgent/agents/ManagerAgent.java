package managerAgent.agents;

import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.agent.hook.modelcalllimit.ModelCallLimitHook;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import data.ResponseSchema;
import lombok.Getter;
import managerAgent.hook.PlanHook;
import managerAgent.tool.RemoteAgentTool;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Component;
import utils.AgentUtils;

@Component
@Getter
public class ManagerAgent {
    private static final String INSTRUCTION = """
            你是旅行规划多智能体系统的主管 Agent。
            你需要理解用户的旅行规划需求，自主拆解路线、交通、景点、餐饮、住宿、天气等子任务。
            对路线和自驾相关任务，优先调用 RouteMakingAgent。
            对景点、行程、餐饮、住宿和预算相关任务，优先调用 TripPlannerAgent。
            每次调用远程 Agent 时，都要把子任务描述清楚，并在最终答案中说明由哪个 Agent 处理了对应任务。
            最终仅输出一个 JSON 对象，格式为 {"response":"完整中文旅行规划结果"}。
            """;

    private final ReactAgent agent;
    private final ObjectMapper objectMapper;

    public ManagerAgent(ChatModel chatModel, RemoteAgentTool remoteAgentTool, ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.agent = AgentUtils.reactAgentBuilder("ManagerAgent", "主管 Agent", chatModel)
                //Agent 长期遵守的工作规则
                .instruction(INSTRUCTION)
                .methodTools(remoteAgentTool)
                .hooks(
                        new PlanHook(),
                        //限制主管最多思考/沟通 8 轮
                        ModelCallLimitHook.builder().runLimit(8).build()
                )
                .outputType(ResponseSchema.class)
                .build();
    }

    public ResponseSchema run(String prompt) {
        String content = AgentUtils.callText(agent, prompt);
        try {
            return objectMapper.readValue(content, ResponseSchema.class);
        }
        catch (JsonProcessingException ex) {
            return new ResponseSchema(content);
        }
    }
}
