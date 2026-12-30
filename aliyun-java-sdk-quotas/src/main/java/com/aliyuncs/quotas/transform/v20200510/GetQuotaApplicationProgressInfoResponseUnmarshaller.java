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

package com.aliyuncs.quotas.transform.v20200510;

import com.aliyuncs.quotas.model.v20200510.GetQuotaApplicationProgressInfoResponse;
import com.aliyuncs.quotas.model.v20200510.GetQuotaApplicationProgressInfoResponse.Module;
import com.aliyuncs.quotas.model.v20200510.GetQuotaApplicationProgressInfoResponse.Module.EstimatedApprovalDuration;
import com.aliyuncs.quotas.model.v20200510.GetQuotaApplicationProgressInfoResponse.Module.ReminderInfo;
import com.aliyuncs.transform.UnmarshallerContext;


public class GetQuotaApplicationProgressInfoResponseUnmarshaller {

	public static GetQuotaApplicationProgressInfoResponse unmarshall(GetQuotaApplicationProgressInfoResponse getQuotaApplicationProgressInfoResponse, UnmarshallerContext _ctx) {
		
		getQuotaApplicationProgressInfoResponse.setRequestId(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.RequestId"));
		getQuotaApplicationProgressInfoResponse.setHttpStatusCode(_ctx.integerValue("GetQuotaApplicationProgressInfoResponse.HttpStatusCode"));
		getQuotaApplicationProgressInfoResponse.setErrorMsg(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.ErrorMsg"));
		getQuotaApplicationProgressInfoResponse.setDynamicCode(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.DynamicCode"));
		getQuotaApplicationProgressInfoResponse.setDynamicMessage(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.DynamicMessage"));
		getQuotaApplicationProgressInfoResponse.setErrorCode(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.ErrorCode"));
		getQuotaApplicationProgressInfoResponse.setSuccess(_ctx.booleanValue("GetQuotaApplicationProgressInfoResponse.Success"));

		Module module = new Module();
		module.setStatus(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.Module.Status"));
		module.setPercent(_ctx.integerValue("GetQuotaApplicationProgressInfoResponse.Module.Percent"));
		module.setApplicationId(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.Module.ApplicationId"));

		EstimatedApprovalDuration estimatedApprovalDuration = new EstimatedApprovalDuration();
		estimatedApprovalDuration.setDuration(_ctx.integerValue("GetQuotaApplicationProgressInfoResponse.Module.EstimatedApprovalDuration.Duration"));
		estimatedApprovalDuration.setUnit(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.Module.EstimatedApprovalDuration.Unit"));
		module.setEstimatedApprovalDuration(estimatedApprovalDuration);

		ReminderInfo reminderInfo = new ReminderInfo();
		reminderInfo.setNextRemindTime(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.Module.ReminderInfo.NextRemindTime"));
		reminderInfo.setCanRemind(_ctx.booleanValue("GetQuotaApplicationProgressInfoResponse.Module.ReminderInfo.CanRemind"));
		reminderInfo.setReason(_ctx.stringValue("GetQuotaApplicationProgressInfoResponse.Module.ReminderInfo.Reason"));
		module.setReminderInfo(reminderInfo);
		getQuotaApplicationProgressInfoResponse.setModule(module);
	 
	 	return getQuotaApplicationProgressInfoResponse;
	}
}