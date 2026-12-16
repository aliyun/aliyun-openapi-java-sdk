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

package com.aliyuncs.quickbi_public.transform.v20220101;

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.quickbi_public.model.v20220101.SetUserCreditLimitResponse;
import com.aliyuncs.quickbi_public.model.v20220101.SetUserCreditLimitResponse.Result;
import com.aliyuncs.quickbi_public.model.v20220101.SetUserCreditLimitResponse.Result.FailedListItem;
import com.aliyuncs.transform.UnmarshallerContext;


public class SetUserCreditLimitResponseUnmarshaller {

	public static SetUserCreditLimitResponse unmarshall(SetUserCreditLimitResponse setUserCreditLimitResponse, UnmarshallerContext _ctx) {
		
		setUserCreditLimitResponse.setRequestId(_ctx.stringValue("SetUserCreditLimitResponse.RequestId"));
		setUserCreditLimitResponse.setSuccess(_ctx.booleanValue("SetUserCreditLimitResponse.Success"));

		Result result = new Result();
		result.setSuccessCount(_ctx.integerValue("SetUserCreditLimitResponse.Result.SuccessCount"));

		List<FailedListItem> failedList = new ArrayList<FailedListItem>();
		for (int i = 0; i < _ctx.lengthValue("SetUserCreditLimitResponse.Result.FailedList.Length"); i++) {
			FailedListItem failedListItem = new FailedListItem();
			failedListItem.setUserId(_ctx.stringValue("SetUserCreditLimitResponse.Result.FailedList["+ i +"].UserId"));
			failedListItem.setNick(_ctx.stringValue("SetUserCreditLimitResponse.Result.FailedList["+ i +"].Nick"));
			failedListItem.setFailReason(_ctx.stringValue("SetUserCreditLimitResponse.Result.FailedList["+ i +"].FailReason"));

			failedList.add(failedListItem);
		}
		result.setFailedList(failedList);
		setUserCreditLimitResponse.setResult(result);
	 
	 	return setUserCreditLimitResponse;
	}
}