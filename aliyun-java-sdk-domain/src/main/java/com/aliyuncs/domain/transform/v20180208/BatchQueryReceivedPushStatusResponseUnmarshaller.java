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

import com.aliyuncs.domain.model.v20180208.BatchQueryReceivedPushStatusResponse;
import com.aliyuncs.domain.model.v20180208.BatchQueryReceivedPushStatusResponse.Module;
import com.aliyuncs.domain.model.v20180208.BatchQueryReceivedPushStatusResponse.Module.Push接收状态结果;
import com.aliyuncs.transform.UnmarshallerContext;


public class BatchQueryReceivedPushStatusResponseUnmarshaller {

	public static BatchQueryReceivedPushStatusResponse unmarshall(BatchQueryReceivedPushStatusResponse batchQueryReceivedPushStatusResponse, UnmarshallerContext _ctx) {
		
		batchQueryReceivedPushStatusResponse.setRequestId(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.RequestId"));
		batchQueryReceivedPushStatusResponse.setAccessDeniedDetail(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.AccessDeniedDetail"));
		batchQueryReceivedPushStatusResponse.setAllowRetry(_ctx.booleanValue("BatchQueryReceivedPushStatusResponse.AllowRetry"));
		batchQueryReceivedPushStatusResponse.setNextToken(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.NextToken"));
		batchQueryReceivedPushStatusResponse.setMaxResults(_ctx.integerValue("BatchQueryReceivedPushStatusResponse.MaxResults"));
		batchQueryReceivedPushStatusResponse.setHttpStatusCode(_ctx.longValue("BatchQueryReceivedPushStatusResponse.HttpStatusCode"));
		batchQueryReceivedPushStatusResponse.setSuccess(_ctx.booleanValue("BatchQueryReceivedPushStatusResponse.Success"));

		Module module = new Module();

		List<Push接收状态结果> pushResults = new ArrayList<Push接收状态结果>();
		for (int i = 0; i < _ctx.lengthValue("BatchQueryReceivedPushStatusResponse.Module.PushResults.Length"); i++) {
			Push接收状态结果 push接收状态结果 = new Push接收状态结果();
			push接收状态结果.setStatus(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.Module.PushResults["+ i +"].Status"));
			push接收状态结果.setPushNo(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.Module.PushResults["+ i +"].PushNo"));
			push接收状态结果.setStatusDesc(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.Module.PushResults["+ i +"].StatusDesc"));
			push接收状态结果.setDomainList(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.Module.PushResults["+ i +"].DomainList"));
			push接收状态结果.setOutBizId(_ctx.stringValue("BatchQueryReceivedPushStatusResponse.Module.PushResults["+ i +"].OutBizId"));

			pushResults.add(push接收状态结果);
		}
		module.setPushResults(pushResults);
		batchQueryReceivedPushStatusResponse.setModule(module);
	 
	 	return batchQueryReceivedPushStatusResponse;
	}
}