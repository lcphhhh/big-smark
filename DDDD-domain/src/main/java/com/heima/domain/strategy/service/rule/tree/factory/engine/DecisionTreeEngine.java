package com.heima.domain.strategy.service.rule.tree.factory.engine;

import com.heima.domain.strategy.model.vo.RuleTreeNodeLineVO;
import com.heima.domain.strategy.model.vo.RuleTreeNodeVO;
import com.heima.domain.strategy.model.vo.RuleTreeVO;
import com.heima.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import com.heima.domain.strategy.service.rule.tree.ILogicTree;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class DecisionTreeEngine {
    private  Map<String, ILogicTree> treeNodeGroup;
    private RuleTreeVO ruleTreeVO;
    public DefaultTreeFactory.StrategyAwardVO process(String userId, Long strategyId, Integer awardId) {
        DefaultTreeFactory.StrategyAwardVO strategyAwardVO=null;
        //先拿到根节点
        String nextNode = ruleTreeVO.getTreeRootRuleNode();
        Map<String, RuleTreeNodeVO> treeNodeMap = ruleTreeVO.getTreeNodeMap();
        while (nextNode != null) {
            RuleTreeNodeVO TreeRootNodeVO = treeNodeMap.get(nextNode);
            List<RuleTreeNodeLineVO> treeNodeLineVOList = TreeRootNodeVO.getTreeNodeLineVOList();
            ILogicTree iLogicTree = treeNodeGroup.get(nextNode);
            DefaultTreeFactory.TreeActionEntry treeActionEntry = iLogicTree.logic(userId, strategyId, awardId);
            strategyAwardVO=treeActionEntry.getStrategyAwardVO();
            nextNode = NextNode(treeNodeLineVOList, treeActionEntry);
        }
        return strategyAwardVO;
    }

   public String NextNode(List<RuleTreeNodeLineVO> treeNodeLineVOList,DefaultTreeFactory.TreeActionEntry treeActionEntry){
        if (treeNodeLineVOList.size()>0) {
           for(RuleTreeNodeLineVO treeNodeLineVO : treeNodeLineVOList){
               //如果得到的结果是放行，则找到连线中等于放行的下一个节点
               if(decisionLogic(treeNodeLineVO,treeActionEntry)){
                 return treeNodeLineVO.getRuleNodeTo();
               }
           }
       }
      return null;
   }

    public  boolean decisionLogic(RuleTreeNodeLineVO treeNodeLineVO,DefaultTreeFactory.TreeActionEntry treeActionEntry){
        switch (treeNodeLineVO.getRuleLimitType()){
            case EQUAL:
                //这里可能有点问题，vo是由数据库的String转来的，不一定与RuleLogicCheckTypeVO的想匹配
                return treeActionEntry.getRuleLogicCheckTypeVO().equals(treeNodeLineVO.getRuleLimitValue());
            // 以下规则暂时不需要实现
            case GT:
            case LT:
            case GE:
            case LE:
            default:
                return false;
        }
    }

}
