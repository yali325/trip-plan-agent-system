package tripPlannerAgent.agents;

import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.agent.hook.skills.SkillsAgentHook;
import com.alibaba.cloud.ai.graph.skills.registry.classpath.ClasspathSkillRegistry;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Component;
import tripPlannerAgent.tool.Calculate;
import utils.AgentUtils;

@Component
public class SuggestSightAgent {
    private static final String INSTRUCTION = """
            你是景点推荐子 Agent，擅长在有限预算内规划精彩、可执行的旅行体验。
            需要时先读取 Suggest-Sights 技能，再结合目的地、时间、预算、季节和用户偏好推荐景点、美食和住宿区域。
            """;

    public ReactAgent create(ChatModel chatModel) {
        ClasspathSkillRegistry skillRegistry = ClasspathSkillRegistry.builder()
                .classpathPath("skills")
                .autoLoad(true)
                .build();

        SkillsAgentHook skillsHook = SkillsAgentHook.builder()
                .skillRegistry(skillRegistry)
                .autoReload(false)
                .build();

        return AgentUtils.reactAgentBuilder("SuggestSightAgent", "擅长景点推荐", chatModel)
                .instruction(INSTRUCTION)
                .hooks(skillsHook)
                .methodTools(new Calculate())
                .outputKey("output")
                .build();
    }
}
