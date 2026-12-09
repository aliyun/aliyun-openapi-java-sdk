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

import com.aliyuncs.domain.model.v20180208.BatchRecallPushResponse;
import com.aliyuncs.domain.model.v20180208.BatchRecallPushResponse.Module;
import com.aliyuncs.domain.model.v20180208.BatchRecallPushResponse.Module.带价PUSH撤回结果;
import com.aliyuncs.transform.UnmarshallerContext;


public class BatchRecallPushResponseUnmarshaller {

	public static BatchRecallPushResponse unmarshall(BatchRecallPushResponse batchRecallPushResponse, UnmarshallerContext _ctx) {
		
		batchRecallPushResponse.setRequestId(_ctx.stringValue("BatchRecallPushResponse.RequestId"));
		batchRecallPushResponse.setAllowRetry(_ctx.booleanValue("BatchRecallPushResponse.AllowRetry"));
		batchRecallPushResponse.setHttpStatusCode(_ctx.longValue("BatchRecallPushResponse.HttpStatusCode"));
		batchRecallPushResponse.setSuccess(_ctx.booleanValue("BatchRecallPushResponse.Success"));

		Module module = new Module();

		List<带价PUSH撤回结果> recallResults = new ArrayList<带价PUSH撤回结果>();
		for (int i = 0; i < _ctx.lengthValue("BatchRecallPushResponse.Module.RecallResults.Length"); i++) {
			带价PUSH撤回结果 带价PUSH撤回结果 = new 带价PUSH撤回结果();
			带价PUSH撤回结果.setMessage(_ctx.stringValue("BatchRecallPushResponse.Module.RecallResults["+ i +"].Message"));
			带价PUSH撤回结果.setOutBizId(_ctx.stringValue("BatchRecallPushResponse.Module.RecallResults["+ i +"].OutBizId"));
			带价PUSH撤回结果.setCode(_ctx.stringValue("BatchRecallPushResponse.Module.RecallResults["+ i +"].Code"));
			带价PUSH撤回结果.setSuccess(_ctx.booleanValue("BatchRecallPushResponse.Module.RecallResults["+ i +"].Success"));

			recallResults.add(带价PUSH撤回结果);
		}
		module.setRecallResults(recallResults);
		batchRecallPushResponse.setModule(module);
	 
	 	return batchRecallPushResponse;
	}
}