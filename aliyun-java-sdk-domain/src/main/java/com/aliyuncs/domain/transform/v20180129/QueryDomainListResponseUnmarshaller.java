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

import com.aliyuncs.domain.model.v20180129.QueryDomainListResponse;
import com.aliyuncs.domain.model.v20180129.QueryDomainListResponse.Domain;
import com.aliyuncs.domain.model.v20180129.QueryDomainListResponse.Domain.TagItem;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryDomainListResponseUnmarshaller {

	public static QueryDomainListResponse unmarshall(QueryDomainListResponse queryDomainListResponse, UnmarshallerContext _ctx) {
		
		queryDomainListResponse.setRequestId(_ctx.stringValue("QueryDomainListResponse.RequestId"));
		queryDomainListResponse.setPrePage(_ctx.booleanValue("QueryDomainListResponse.PrePage"));
		queryDomainListResponse.setCurrentPageNum(_ctx.integerValue("QueryDomainListResponse.CurrentPageNum"));
		queryDomainListResponse.setPageSize(_ctx.integerValue("QueryDomainListResponse.PageSize"));
		queryDomainListResponse.setTotalPageNum(_ctx.integerValue("QueryDomainListResponse.TotalPageNum"));
		queryDomainListResponse.setTotalItemNum(_ctx.integerValue("QueryDomainListResponse.TotalItemNum"));
		queryDomainListResponse.setNextPage(_ctx.booleanValue("QueryDomainListResponse.NextPage"));

		List<Domain> data = new ArrayList<Domain>();
		for (int i = 0; i < _ctx.lengthValue("QueryDomainListResponse.Data.Length"); i++) {
			Domain domain = new Domain();
			domain.setAutoRenewEnabled(_ctx.booleanValue("QueryDomainListResponse.Data["+ i +"].AutoRenewEnabled"));
			domain.setRegistrantType(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].RegistrantType"));
			domain.setExpirationCurrDateDiff(_ctx.integerValue("QueryDomainListResponse.Data["+ i +"].ExpirationCurrDateDiff"));
			domain.setRegistrationDate(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].RegistrationDate"));
			domain.setRegistrationDateLong(_ctx.longValue("QueryDomainListResponse.Data["+ i +"].RegistrationDateLong"));
			domain.setResourceGroupId(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].ResourceGroupId"));
			domain.setDomainName(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DomainName"));
			domain.setInstanceId(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].InstanceId"));
			domain.setDomainGroupId(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DomainGroupId"));
			domain.setPremium(_ctx.booleanValue("QueryDomainListResponse.Data["+ i +"].Premium"));
			domain.setProductId(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].ProductId"));
			domain.setDomainAuditStatus(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DomainAuditStatus"));
			domain.setCcompany(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].Ccompany"));
			domain.setRemark(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].Remark"));
			domain.setExpirationDateLong(_ctx.longValue("QueryDomainListResponse.Data["+ i +"].ExpirationDateLong"));
			domain.setDomainType(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DomainType"));
			domain.setExpirationDateStatus(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].ExpirationDateStatus"));
			domain.setDomainGroupName(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DomainGroupName"));
			domain.setExpirationDate(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].ExpirationDate"));
			domain.setRegistrar(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].Registrar"));
			domain.setChgholderStatus(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].ChgholderStatus"));
			domain.setDomainStatus(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DomainStatus"));

			List<String> dnsList = new ArrayList<String>();
			for (int j = 0; j < _ctx.lengthValue("QueryDomainListResponse.Data["+ i +"].DnsList.Length"); j++) {
				dnsList.add(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].DnsList["+ j +"]"));
			}
			domain.setDnsList(dnsList);

			List<TagItem> tag = new ArrayList<TagItem>();
			for (int j = 0; j < _ctx.lengthValue("QueryDomainListResponse.Data["+ i +"].Tag.Length"); j++) {
				TagItem tagItem = new TagItem();
				tagItem.setValue(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].Tag["+ j +"].Value"));
				tagItem.setKey(_ctx.stringValue("QueryDomainListResponse.Data["+ i +"].Tag["+ j +"].Key"));

				tag.add(tagItem);
			}
			domain.setTag(tag);

			data.add(domain);
		}
		queryDomainListResponse.setData(data);
	 
	 	return queryDomainListResponse;
	}
}