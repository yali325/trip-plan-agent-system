package tripPlannerAgent.agents;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.skill.AgentSkill;
import io.agentscope.core.skill.SkillBox;
import io.agentscope.core.skill.util.JarSkillRepositoryAdapter;
import io.agentscope.core.tool.Toolkit;
import tripPlannerAgent.tool.Calculate;
import utils.AgentUtils;

import java.io.IOException;

public class SuggestSightAgent {
    //创建景点推荐Agent
    public ReActAgent getSuggestSightAgent() {
        Toolkit toolkit = new Toolkit();
        //构建skill，将工具包和skill结合
        SkillBox skillBox = new SkillBox();

        //以文件形式读取skill.md
        JarSkillRepositoryAdapter repo = null;

        try{
            repo = new JarSkillRepositoryAdapter(
                    "skills"
            );
        }catch (IOException e){
            e.printStackTrace();
        }
        //景点推荐技能
        AgentSkill suggestSightSkill = repo.getSkill("Suggest-Sights");
        skillBox.registerSkill(suggestSightSkill);
        //注册工具
        skillBox.registration().tool(new Calculate());

        ReActAgent.Builder builder = AgentUtils.getReActAgentBuilder(
                        "SuggestSightAgent",
                        "擅长景点推荐"
                )
                //挂载工具包
                .toolkit(toolkit)
                //挂载Skills
                .skillBox(skillBox);
        return builder.build();
    }
}
