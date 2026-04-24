package managerAgent.plan;

import io.agentscope.core.plan.PlanNotebook;

/**
 * 自定义 Agent自主分解旅游规划任务
 */
public class TripPlan {
    //Agent 自主规划 & 自主决策
    public PlanNotebook getPlan(){
        return PlanNotebook.builder()
                .needUserConfirm(false)
                .maxSubtasks(5)
                .build();
    }
}
