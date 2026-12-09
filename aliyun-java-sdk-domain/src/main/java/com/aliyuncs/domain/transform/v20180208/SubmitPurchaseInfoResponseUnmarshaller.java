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

import com.aliyuncs.domain.model.v20180208.SubmitPurchaseInfoResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class SubmitPurchaseInfoResponseUnmarshaller {

	public static SubmitPurchaseInfoResponse unmarshall(SubmitPurchaseInfoResponse submitPurchaseInfoResponse, UnmarshallerContext _ctx) {
		
		submitPurchaseInfoResponse.setRequestId(_ctx.stringValue("SubmitPurchaseInfoResponse.RequestId"));
		submitPurchaseInfoResponse.setAllowRetry(_ctx.booleanValue("SubmitPurchaseInfoResponse.AllowRetry"));
		submitPurchaseInfoResponse.setHttpStatusCode(_ctx.integerValue("SubmitPurchaseInfoResponse.HttpStatusCode"));
		submitPurchaseInfoResponse.setErrorMsg(_ctx.stringValue("SubmitPurchaseInfoResponse.ErrorMsg"));
		submitPurchaseInfoResponse.setDynamicCode(_ctx.stringValue("SubmitPurchaseInfoResponse.DynamicCode"));
		submitPurchaseInfoResponse.setDynamicMessage(_ctx.stringValue("SubmitPurchaseInfoResponse.DynamicMessage"));
		submitPurchaseInfoResponse.setErrorCode(_ctx.stringValue("SubmitPurchaseInfoResponse.ErrorCode"));
		submitPurchaseInfoResponse.setSuccess(_ctx.booleanValue("SubmitPurchaseInfoResponse.Success"));
		submitPurchaseInfoResponse.setAppName(_ctx.stringValue("SubmitPurchaseInfoResponse.AppName"));

		List<String> errorArgs = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("SubmitPurchaseInfoResponse.ErrorArgs.Length"); i++) {
			errorArgs.add(_ctx.stringValue("SubmitPurchaseInfoResponse.ErrorArgs["+ i +"]"));
		}
		submitPurchaseInfoResponse.setErrorArgs(errorArgs);
	 
	 	return submitPurchaseInfoResponse;
	}
}