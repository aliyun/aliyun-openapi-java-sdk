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

import com.aliyuncs.domain.model.v20180208.AcceptPushResponse;
import com.aliyuncs.domain.model.v20180208.AcceptPushResponse.Module;
import com.aliyuncs.transform.UnmarshallerContext;


public class AcceptPushResponseUnmarshaller {

	public static AcceptPushResponse unmarshall(AcceptPushResponse acceptPushResponse, UnmarshallerContext _ctx) {
		
		acceptPushResponse.setRequestId(_ctx.stringValue("AcceptPushResponse.RequestId"));
		acceptPushResponse.setAccessDeniedDetail(_ctx.stringValue("AcceptPushResponse.AccessDeniedDetail"));
		acceptPushResponse.setAllowRetry(_ctx.booleanValue("AcceptPushResponse.AllowRetry"));
		acceptPushResponse.setHttpStatusCode(_ctx.longValue("AcceptPushResponse.HttpStatusCode"));
		acceptPushResponse.setSuccess(_ctx.booleanValue("AcceptPushResponse.Success"));

		Module module = new Module();
		module.setPushNo(_ctx.stringValue("AcceptPushResponse.Module.PushNo"));
		module.setMessage(_ctx.stringValue("AcceptPushResponse.Module.Message"));
		module.setCode(_ctx.stringValue("AcceptPushResponse.Module.Code"));
		module.setSuccess(_ctx.booleanValue("AcceptPushResponse.Module.Success"));
		acceptPushResponse.setModule(module);
	 
	 	return acceptPushResponse;
	}
}