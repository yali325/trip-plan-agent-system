package tripPlannerAgent.agents;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.a2a.server.AgentScopeA2aServer;
import io.agentscope.core.a2a.server.card.ConfigurableAgentCard;
import io.agentscope.core.skill.SkillBox;
import io.agentscope.core.tool.Toolkit;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import utils.AgentUtils;

@Component
public class TripPlannerAgent {

    @Bean
    public ReActAgent getTripPlannerAgent() {
        Toolkit toolkit = new Toolkit();

        SuggestSightAgent suggestSightAgent = new SuggestSightAgent();

        //将子agent放入工具包
        toolkit.registration().subAgent(
                () -> suggestSightAgent.getSuggestSightAgent()
        ).apply();

        ReActAgent.Builder builder =  AgentUtils.getReActAgentBuilder(
                "TripPlannerAgent",
                "擅长处理景点行程规划"
        );
        return builder.build();

        /*ConfigurableAgentCard agentCard = new ConfigurableAgentCard.Builder()
                .name("TripPlannerAgent")
                .description("行程规划Agent")
                        .build();

        // 将agent手动写入agentscope自带的注册中心
        AgentScopeA2aServer.builder(builder)
                .agentCard(agentCard)
                .build();*/
    }
}
