package routeMakingAgent.agents;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.a2a.server.AgentScopeA2aServer;
import io.agentscope.core.a2a.server.card.ConfigurableAgentCard;
import io.agentscope.core.tool.Toolkit;
import io.agentscope.core.tool.mcp.McpClientWrapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import routeMakingAgent.mcp.BaiduMapMCP;
import utils.AgentUtils;
import utils.ToolUtils;

@Component
public class RouteMakingAgent {

    @Bean
    public ReActAgent getRouteMakingAgent() {
        BaiduMapMCP mcp = new BaiduMapMCP();
        //创建并初始化百度地图客户端
        mcp.getBaiduMapMCP();
        McpClientWrapper mcpClientWrapper = mcp.initBaiduMapMCP();
//
        ToolUtils toolUtils = new ToolUtils();
        Toolkit toolkit = toolUtils.getToolkit(new BaiduMapMCP());

        ReActAgent.Builder builder =  AgentUtils.getReActAgentBuilder(
                "RouteMakingAgent",
                "擅长处理自驾游路线制定"
        )
                .toolkit(toolkit);
        return builder.build();

        /*ConfigurableAgentCard agentCard = new ConfigurableAgentCard.Builder()
                .name("RouteMakingAgent")
                .description("路线制定Agent")
                .build();

        //将智能体卡片添加到 Nacos
        AgentScopeA2aServer.builder(builder)
                .agentCard(agentCard)
                .build();*/
    }
}
