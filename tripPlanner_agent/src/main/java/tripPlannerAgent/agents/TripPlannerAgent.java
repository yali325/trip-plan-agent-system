package tripPlannerAgent.agents;

import com.alibaba.cloud.ai.graph.agent.AgentTool;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.agent.hook.modelcalllimit.ModelCallLimitHook;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import tripPlannerAgent.tool.Calculate;
import utils.AgentUtils;

@Component
public class TripPlannerAgent {
    private static final String INSTRUCTION = """
            你是行程规划 Agent，擅长把旅行需求拆成每日行程、景点顺序、餐饮、住宿、预算和天气注意事项。
            景点推荐、特色美食和住宿区域建议优先调用 SuggestSightAgent 子 Agent。
            输出中文结果，结构清晰，包含每日安排、推荐理由、预算提示和注意事项。
            """;

    @Bean(name = "TripPlannerAgent")
    public ReactAgent getTripPlannerAgent(ChatModel chatModel, SuggestSightAgent suggestSightAgent) {
        ReactAgent sightAgent = suggestSightAgent.create(chatModel);

        return AgentUtils.reactAgentBuilder(
                        "TripPlannerAgent",
                        "擅长处理景点行程规划",
                        chatModel
                )
                .instruction(INSTRUCTION)
                .tools(AgentTool.create(sightAgent))
                .methodTools(new Calculate())
                .hooks(ModelCallLimitHook.builder().runLimit(8).build())
                .outputKey("output")
                .build();
    }
}
