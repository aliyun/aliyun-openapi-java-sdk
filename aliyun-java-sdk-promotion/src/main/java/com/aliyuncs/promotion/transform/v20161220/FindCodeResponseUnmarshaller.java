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

package com.aliyuncs.promotion.transform.v20161220;

import com.aliyuncs.promotion.model.v20161220.FindCodeResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class FindCodeResponseUnmarshaller {

	public static FindCodeResponse unmarshall(FindCodeResponse findCodeResponse, UnmarshallerContext _ctx) {
		
		findCodeResponse.setMsg(_ctx.stringValue("FindCodeResponse.msg"));
		findCodeResponse.setCode(_ctx.stringValue("FindCodeResponse.code"));
		findCodeResponse.setRestrictSingleUser(_ctx.integerValue("FindCodeResponse.restrictSingleUser"));
		findCodeResponse.setEffectiveTime(_ctx.stringValue("FindCodeResponse.effectiveTime"));
		findCodeResponse.setPromotionCode(_ctx.stringValue("FindCodeResponse.promotionCode"));
		findCodeResponse.setOwnerId(_ctx.longValue("FindCodeResponse.ownerId"));
		findCodeResponse.setRestrictAllUser(_ctx.integerValue("FindCodeResponse.restrictAllUser"));
		findCodeResponse.setActivityCode(_ctx.stringValue("FindCodeResponse.activityCode"));
		findCodeResponse.setOwnerHid(_ctx.longValue("FindCodeResponse.ownerHid"));
		findCodeResponse.setExpireTime(_ctx.stringValue("FindCodeResponse.expireTime"));
		findCodeResponse.setSuitableCrow(_ctx.integerValue("FindCodeResponse.suitableCrow"));
		findCodeResponse.setNiche(_ctx.integerValue("FindCodeResponse.niche"));
		findCodeResponse.setId(_ctx.integerValue("FindCodeResponse.id"));
	 
	 	return findCodeResponse;
	}
}