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

package com.aliyuncs.domain.transform.v20180129;

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.domain.model.v20180129.DomainKnowledgeRetrieveResponse;
import com.aliyuncs.domain.model.v20180129.DomainKnowledgeRetrieveResponse.Result;
import com.aliyuncs.transform.UnmarshallerContext;


public class DomainKnowledgeRetrieveResponseUnmarshaller {

	public static DomainKnowledgeRetrieveResponse unmarshall(DomainKnowledgeRetrieveResponse domainKnowledgeRetrieveResponse, UnmarshallerContext _ctx) {
		
		domainKnowledgeRetrieveResponse.setRequestId(_ctx.stringValue("DomainKnowledgeRetrieveResponse.RequestId"));

		List<Result> data = new ArrayList<Result>();
		for (int i = 0; i < _ctx.lengthValue("DomainKnowledgeRetrieveResponse.Data.Length"); i++) {
			Result result = new Result();
			result.setScore(_ctx.doubleValue("DomainKnowledgeRetrieveResponse.Data["+ i +"].Score"));
			result.setText(_ctx.stringValue("DomainKnowledgeRetrieveResponse.Data["+ i +"].Text"));
			result.setSource(_ctx.stringValue("DomainKnowledgeRetrieveResponse.Data["+ i +"].Source"));

			data.add(result);
		}
		domainKnowledgeRetrieveResponse.setData(data);
	 
	 	return domainKnowledgeRetrieveResponse;
	}
}