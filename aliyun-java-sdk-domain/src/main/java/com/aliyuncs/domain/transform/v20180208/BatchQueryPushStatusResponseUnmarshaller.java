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

import com.aliyuncs.domain.model.v20180208.BatchQueryPushStatusResponse;
import com.aliyuncs.domain.model.v20180208.BatchQueryPushStatusResponse.Module;
import com.aliyuncs.domain.model.v20180208.BatchQueryPushStatusResponse.Module.PUSH状态结果;
import com.aliyuncs.transform.UnmarshallerContext;


public class BatchQueryPushStatusResponseUnmarshaller {

	public static BatchQueryPushStatusResponse unmarshall(BatchQueryPushStatusResponse batchQueryPushStatusResponse, UnmarshallerContext _ctx) {
		
		batchQueryPushStatusResponse.setRequestId(_ctx.stringValue("BatchQueryPushStatusResponse.RequestId"));
		batchQueryPushStatusResponse.setAllowRetry(_ctx.booleanValue("BatchQueryPushStatusResponse.AllowRetry"));
		batchQueryPushStatusResponse.setNextToken(_ctx.stringValue("BatchQueryPushStatusResponse.NextToken"));
		batchQueryPushStatusResponse.setMaxResults(_ctx.integerValue("BatchQueryPushStatusResponse.MaxResults"));
		batchQueryPushStatusResponse.setHttpStatusCode(_ctx.longValue("BatchQueryPushStatusResponse.HttpStatusCode"));
		batchQueryPushStatusResponse.setSuccess(_ctx.booleanValue("BatchQueryPushStatusResponse.Success"));

		Module module = new Module();

		List<PUSH状态结果> pushResults = new ArrayList<PUSH状态结果>();
		for (int i = 0; i < _ctx.lengthValue("BatchQueryPushStatusResponse.Module.PushResults.Length"); i++) {
			PUSH状态结果 pUSH状态结果 = new PUSH状态结果();
			pUSH状态结果.setStatus(_ctx.stringValue("BatchQueryPushStatusResponse.Module.PushResults["+ i +"].Status"));
			pUSH状态结果.setPushNo(_ctx.stringValue("BatchQueryPushStatusResponse.Module.PushResults["+ i +"].PushNo"));
			pUSH状态结果.setStatusDesc(_ctx.stringValue("BatchQueryPushStatusResponse.Module.PushResults["+ i +"].StatusDesc"));
			pUSH状态结果.setOutBizId(_ctx.stringValue("BatchQueryPushStatusResponse.Module.PushResults["+ i +"].OutBizId"));

			pushResults.add(pUSH状态结果);
		}
		module.setPushResults(pushResults);
		batchQueryPushStatusResponse.setModule(module);
	 
	 	return batchQueryPushStatusResponse;
	}
}