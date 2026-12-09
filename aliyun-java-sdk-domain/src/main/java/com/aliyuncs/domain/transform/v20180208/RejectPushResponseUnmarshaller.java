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

import com.aliyuncs.domain.model.v20180208.RejectPushResponse;
import com.aliyuncs.domain.model.v20180208.RejectPushResponse.Module;
import com.aliyuncs.transform.UnmarshallerContext;


public class RejectPushResponseUnmarshaller {

	public static RejectPushResponse unmarshall(RejectPushResponse rejectPushResponse, UnmarshallerContext _ctx) {
		
		rejectPushResponse.setRequestId(_ctx.stringValue("RejectPushResponse.RequestId"));
		rejectPushResponse.setAccessDeniedDetail(_ctx.stringValue("RejectPushResponse.AccessDeniedDetail"));
		rejectPushResponse.setAllowRetry(_ctx.booleanValue("RejectPushResponse.AllowRetry"));
		rejectPushResponse.setHttpStatusCode(_ctx.longValue("RejectPushResponse.HttpStatusCode"));
		rejectPushResponse.setSuccess(_ctx.booleanValue("RejectPushResponse.Success"));

		Module module = new Module();
		module.setPushNo(_ctx.stringValue("RejectPushResponse.Module.PushNo"));
		module.setMessage(_ctx.stringValue("RejectPushResponse.Module.Message"));
		module.setCode(_ctx.stringValue("RejectPushResponse.Module.Code"));
		module.setSuccess(_ctx.booleanValue("RejectPushResponse.Module.Success"));
		rejectPushResponse.setModule(module);
	 
	 	return rejectPushResponse;
	}
}