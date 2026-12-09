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

import com.aliyuncs.domain.model.v20180208.QueryBuyerDomainTradeRecordsResponse;
import com.aliyuncs.domain.model.v20180208.QueryBuyerDomainTradeRecordsResponse.Module;
import com.aliyuncs.domain.model.v20180208.QueryBuyerDomainTradeRecordsResponse.Module.OrderList;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryBuyerDomainTradeRecordsResponseUnmarshaller {

	public static QueryBuyerDomainTradeRecordsResponse unmarshall(QueryBuyerDomainTradeRecordsResponse queryBuyerDomainTradeRecordsResponse, UnmarshallerContext _ctx) {
		
		queryBuyerDomainTradeRecordsResponse.setRequestId(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.RequestId"));

		Module module = new Module();
		module.setCurrentPageNum(_ctx.integerValue("QueryBuyerDomainTradeRecordsResponse.Module.CurrentPageNum"));
		module.setPageSize(_ctx.integerValue("QueryBuyerDomainTradeRecordsResponse.Module.PageSize"));
		module.setTotalPageNum(_ctx.integerValue("QueryBuyerDomainTradeRecordsResponse.Module.TotalPageNum"));
		module.setTotalItemNum(_ctx.integerValue("QueryBuyerDomainTradeRecordsResponse.Module.TotalItemNum"));

		List<OrderList> data = new ArrayList<OrderList>();
		for (int i = 0; i < _ctx.lengthValue("QueryBuyerDomainTradeRecordsResponse.Module.Data.Length"); i++) {
			OrderList orderList = new OrderList();
			orderList.setStatus(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].Status"));
			orderList.setDeliveryTime(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].DeliveryTime"));
			orderList.setDomainName(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].DomainName"));
			orderList.setTradeId(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].TradeId"));
			orderList.setCurrency(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].Currency"));
			orderList.setTradeType(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].TradeType"));
			orderList.setTradePrice(_ctx.floatValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].TradePrice"));
			orderList.setPayTime(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].PayTime"));
			orderList.setBizId(_ctx.stringValue("QueryBuyerDomainTradeRecordsResponse.Module.Data["+ i +"].BizId"));

			data.add(orderList);
		}
		module.setData(data);
		queryBuyerDomainTradeRecordsResponse.setModule(module);
	 
	 	return queryBuyerDomainTradeRecordsResponse;
	}
}