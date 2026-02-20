package com.arsc.demo.mapper;

import com.arsc.common.mybatis.annotation.DataColumn;
import com.arsc.common.mybatis.annotation.DataPermission;
import com.arsc.common.mybatis.core.mapper.BaseMapperPlus;
import com.arsc.demo.domain.TestTree;
import com.arsc.demo.domain.vo.TestTreeVo;

/**
 * 测试树表Mapper接口
 *
 * @author Lion Li
 * @date 2021-07-26
 */
@DataPermission({
    @DataColumn(key = "deptName", value = "dept_id"),
    @DataColumn(key = "userName", value = "user_id")
})
public interface TestTreeMapper extends BaseMapperPlus<TestTree, TestTreeVo> {

}
