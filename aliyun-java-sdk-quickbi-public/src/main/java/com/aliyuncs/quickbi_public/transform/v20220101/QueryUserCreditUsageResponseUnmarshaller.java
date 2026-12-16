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

import com.aliyuncs.quickbi_public.model.v20220101.QueryUserCreditUsageResponse;
import com.aliyuncs.quickbi_public.model.v20220101.QueryUserCreditUsageResponse.Result;
import com.aliyuncs.quickbi_public.model.v20220101.QueryUserCreditUsageResponse.Result.RecordsItem;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryUserCreditUsageResponseUnmarshaller {

	public static QueryUserCreditUsageResponse unmarshall(QueryUserCreditUsageResponse queryUserCreditUsageResponse, UnmarshallerContext _ctx) {
		
		queryUserCreditUsageResponse.setRequestId(_ctx.stringValue("QueryUserCreditUsageResponse.RequestId"));
		queryUserCreditUsageResponse.setSuccess(_ctx.booleanValue("QueryUserCreditUsageResponse.Success"));

		Result result = new Result();
		result.setHasMore(_ctx.booleanValue("QueryUserCreditUsageResponse.Result.HasMore"));
		result.setPageNum(_ctx.integerValue("QueryUserCreditUsageResponse.Result.PageNum"));
		result.setPageSize(_ctx.integerValue("QueryUserCreditUsageResponse.Result.PageSize"));
		result.setTotal(_ctx.longValue("QueryUserCreditUsageResponse.Result.Total"));

		List<RecordsItem> records = new ArrayList<RecordsItem>();
		for (int i = 0; i < _ctx.lengthValue("QueryUserCreditUsageResponse.Result.Records.Length"); i++) {
			RecordsItem recordsItem = new RecordsItem();
			recordsItem.setRemainingCredit(_ctx.doubleValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].RemainingCredit"));
			recordsItem.setConsumeProgress(_ctx.doubleValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].ConsumeProgress"));
			recordsItem.setUserId(_ctx.stringValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].UserId"));
			recordsItem.setNick(_ctx.stringValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].Nick"));
			recordsItem.setUsedCredit(_ctx.doubleValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].UsedCredit"));
			recordsItem.setYunAccount(_ctx.stringValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].YunAccount"));
			recordsItem.setCreditLimit(_ctx.doubleValue("QueryUserCreditUsageResponse.Result.Records["+ i +"].CreditLimit"));

			records.add(recordsItem);
		}
		result.setRecords(records);
		queryUserCreditUsageResponse.setResult(result);
	 
	 	return queryUserCreditUsageResponse;
	}
}