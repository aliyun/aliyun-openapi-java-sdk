/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.aliyuncs.domain.transform.v20180208;

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.domain.model.v20180208.QueryPendingPushListResponse;
import com.aliyuncs.domain.model.v20180208.QueryPendingPushListResponse.Module;
import com.aliyuncs.domain.model.v20180208.QueryPendingPushListResponse.Module.待接收Push信息;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryPendingPushListResponseUnmarshaller {

	public static QueryPendingPushListResponse unmarshall(QueryPendingPushListResponse queryPendingPushListResponse, UnmarshallerContext _ctx) {
		
		queryPendingPushListResponse.setRequestId(_ctx.stringValue("QueryPendingPushListResponse.RequestId"));
		queryPendingPushListResponse.setAccessDeniedDetail(_ctx.stringValue("QueryPendingPushListResponse.AccessDeniedDetail"));
		queryPendingPushListResponse.setAllowRetry(_ctx.booleanValue("QueryPendingPushListResponse.AllowRetry"));
		queryPendingPushListResponse.setNextToken(_ctx.stringValue("QueryPendingPushListResponse.NextToken"));
		queryPendingPushListResponse.setMaxResults(_ctx.integerValue("QueryPendingPushListResponse.MaxResults"));
		queryPendingPushListResponse.setHttpStatusCode(_ctx.longValue("QueryPendingPushListResponse.HttpStatusCode"));
		queryPendingPushListResponse.setSuccess(_ctx.booleanValue("QueryPendingPushListResponse.Success"));

		Module module = new Module();
		module.setTotalCount(_ctx.integerValue("QueryPendingPushListResponse.Module.TotalCount"));
		module.setPageNum(_ctx.integerValue("QueryPendingPushListResponse.Module.PageNum"));
		module.setPageSize(_ctx.integerValue("QueryPendingPushListResponse.Module.PageSize"));

		List<待接收Push信息> pushList = new ArrayList<待接收Push信息>();
		for (int i = 0; i < _ctx.lengthValue("QueryPendingPushListResponse.Module.PushList.Length"); i++) {
			待接收Push信息 待接收Push信息 = new 待接收Push信息();
			待接收Push信息.setPushNo(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].PushNo"));
			待接收Push信息.setTradeMoney(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].TradeMoney"));
			待接收Push信息.setPushTime(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].PushTime"));
			待接收Push信息.setSellerRemark(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].SellerRemark"));
			待接收Push信息.setOutBizId(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].OutBizId"));
			待接收Push信息.setDomainList(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].DomainList"));
			待接收Push信息.setExpireTime(_ctx.stringValue("QueryPendingPushListResponse.Module.PushList["+ i +"].ExpireTime"));
			待接收Push信息.setDomainCount(_ctx.integerValue("QueryPendingPushListResponse.Module.PushList["+ i +"].DomainCount"));

			pushList.add(待接收Push信息);
		}
		module.setPushList(pushList);
		queryPendingPushListResponse.setModule(module);
	 
	 	return queryPendingPushListResponse;
	}
}