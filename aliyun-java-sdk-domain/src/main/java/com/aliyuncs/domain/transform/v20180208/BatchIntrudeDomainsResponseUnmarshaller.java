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

import com.aliyuncs.domain.model.v20180208.BatchIntrudeDomainsResponse;
import com.aliyuncs.domain.model.v20180208.BatchIntrudeDomainsResponse.Data;
import com.aliyuncs.domain.model.v20180208.BatchIntrudeDomainsResponse.Data.FailureListItem;
import com.aliyuncs.domain.model.v20180208.BatchIntrudeDomainsResponse.Data.SuccessListItem;
import com.aliyuncs.transform.UnmarshallerContext;


public class BatchIntrudeDomainsResponseUnmarshaller {

	public static BatchIntrudeDomainsResponse unmarshall(BatchIntrudeDomainsResponse batchIntrudeDomainsResponse, UnmarshallerContext _ctx) {
		
		batchIntrudeDomainsResponse.setRequestId(_ctx.stringValue("BatchIntrudeDomainsResponse.RequestId"));

		Data data = new Data();
		data.setFailureCount(_ctx.integerValue("BatchIntrudeDomainsResponse.Data.FailureCount"));
		data.setSuccessCount(_ctx.integerValue("BatchIntrudeDomainsResponse.Data.SuccessCount"));

		List<FailureListItem> failureList = new ArrayList<FailureListItem>();
		for (int i = 0; i < _ctx.lengthValue("BatchIntrudeDomainsResponse.Data.FailureList.Length"); i++) {
			FailureListItem failureListItem = new FailureListItem();
			failureListItem.setDomainName(_ctx.stringValue("BatchIntrudeDomainsResponse.Data.FailureList["+ i +"].DomainName"));
			failureListItem.setErrorMsg(_ctx.stringValue("BatchIntrudeDomainsResponse.Data.FailureList["+ i +"].ErrorMsg"));
			failureListItem.setErrorCode(_ctx.stringValue("BatchIntrudeDomainsResponse.Data.FailureList["+ i +"].ErrorCode"));
			failureListItem.setSuccess(_ctx.booleanValue("BatchIntrudeDomainsResponse.Data.FailureList["+ i +"].Success"));

			failureList.add(failureListItem);
		}
		data.setFailureList(failureList);

		List<SuccessListItem> successList = new ArrayList<SuccessListItem>();
		for (int i = 0; i < _ctx.lengthValue("BatchIntrudeDomainsResponse.Data.SuccessList.Length"); i++) {
			SuccessListItem successListItem = new SuccessListItem();
			successListItem.setDomainName(_ctx.stringValue("BatchIntrudeDomainsResponse.Data.SuccessList["+ i +"].DomainName"));
			successListItem.setErrorMsg(_ctx.stringValue("BatchIntrudeDomainsResponse.Data.SuccessList["+ i +"].ErrorMsg"));
			successListItem.setErrorCode(_ctx.stringValue("BatchIntrudeDomainsResponse.Data.SuccessList["+ i +"].ErrorCode"));
			successListItem.setSuccess(_ctx.booleanValue("BatchIntrudeDomainsResponse.Data.SuccessList["+ i +"].Success"));

			successList.add(successListItem);
		}
		data.setSuccessList(successList);
		batchIntrudeDomainsResponse.setData(data);
	 
	 	return batchIntrudeDomainsResponse;
	}
}