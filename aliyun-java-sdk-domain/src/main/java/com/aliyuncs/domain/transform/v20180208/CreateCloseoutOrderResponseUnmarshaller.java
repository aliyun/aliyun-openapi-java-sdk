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

import com.aliyuncs.domain.model.v20180208.CreateCloseoutOrderResponse;
import com.aliyuncs.domain.model.v20180208.CreateCloseoutOrderResponse.Module;
import java.util.Map;
import com.aliyuncs.transform.UnmarshallerContext;


public class CreateCloseoutOrderResponseUnmarshaller {

	public static CreateCloseoutOrderResponse unmarshall(CreateCloseoutOrderResponse createCloseoutOrderResponse, UnmarshallerContext _ctx) {
		
		createCloseoutOrderResponse.setRequestId(_ctx.stringValue("CreateCloseoutOrderResponse.RequestId"));

		Module module = new Module();
		module.setRequestId(_ctx.stringValue("CreateCloseoutOrderResponse.Module.RequestId"));
		module.setDomainName(_ctx.stringValue("CreateCloseoutOrderResponse.Module.DomainName"));
		module.setBizIds(_ctx.mapValue("CreateCloseoutOrderResponse.Module.BizIds"));
		module.setOrderNo(_ctx.stringValue("CreateCloseoutOrderResponse.Module.OrderNo"));
		module.setNeedPay(_ctx.booleanValue("CreateCloseoutOrderResponse.Module.NeedPay"));
		module.setPayUrl(_ctx.stringValue("CreateCloseoutOrderResponse.Module.PayUrl"));
		module.setExtend(_ctx.mapValue("CreateCloseoutOrderResponse.Module.Extend"));
		module.setOrderSumMoney(_ctx.doubleValue("CreateCloseoutOrderResponse.Module.OrderSumMoney"));
		module.setPayMoney(_ctx.doubleValue("CreateCloseoutOrderResponse.Module.PayMoney"));
		module.setOutOrderNo(_ctx.stringValue("CreateCloseoutOrderResponse.Module.OutOrderNo"));

		List<Map<Object, Object>> ignoredDomains = _ctx.listMapValue("CreateCloseoutOrderResponse.Module.IgnoredDomains");
		module.setIgnoredDomains(ignoredDomains);

		List<String> domainTradeRiskWarn = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("CreateCloseoutOrderResponse.Module.DomainTradeRiskWarn.Length"); i++) {
			domainTradeRiskWarn.add(_ctx.stringValue("CreateCloseoutOrderResponse.Module.DomainTradeRiskWarn["+ i +"]"));
		}
		module.setDomainTradeRiskWarn(domainTradeRiskWarn);

		List<String> buyerBlockTrade = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("CreateCloseoutOrderResponse.Module.BuyerBlockTrade.Length"); i++) {
			buyerBlockTrade.add(_ctx.stringValue("CreateCloseoutOrderResponse.Module.BuyerBlockTrade["+ i +"]"));
		}
		module.setBuyerBlockTrade(buyerBlockTrade);

		List<String> domainBlockTrade = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("CreateCloseoutOrderResponse.Module.DomainBlockTrade.Length"); i++) {
			domainBlockTrade.add(_ctx.stringValue("CreateCloseoutOrderResponse.Module.DomainBlockTrade["+ i +"]"));
		}
		module.setDomainBlockTrade(domainBlockTrade);

		List<Long> realNameTemplate = new ArrayList<Long>();
		for (int i = 0; i < _ctx.lengthValue("CreateCloseoutOrderResponse.Module.RealNameTemplate.Length"); i++) {
			realNameTemplate.add(_ctx.longValue("CreateCloseoutOrderResponse.Module.RealNameTemplate["+ i +"]"));
		}
		module.setRealNameTemplate(realNameTemplate);
		createCloseoutOrderResponse.setModule(module);
	 
	 	return createCloseoutOrderResponse;
	}
}