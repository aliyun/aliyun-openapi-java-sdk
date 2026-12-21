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

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.promotion.model.v20161220.FindLatestUserCodeResponse;
import com.aliyuncs.promotion.model.v20161220.FindLatestUserCodeResponse.PromotionCode;
import com.aliyuncs.transform.UnmarshallerContext;


public class FindLatestUserCodeResponseUnmarshaller {

	public static FindLatestUserCodeResponse unmarshall(FindLatestUserCodeResponse findLatestUserCodeResponse, UnmarshallerContext _ctx) {
		
		findLatestUserCodeResponse.setMsg(_ctx.stringValue("FindLatestUserCodeResponse.msg"));
		findLatestUserCodeResponse.setCode(_ctx.stringValue("FindLatestUserCodeResponse.code"));

		List<PromotionCode> data = new ArrayList<PromotionCode>();
		for (int i = 0; i < _ctx.lengthValue("FindLatestUserCodeResponse.data.Length"); i++) {
			PromotionCode promotionCode = new PromotionCode();
			promotionCode.setActivityCode(_ctx.stringValue("FindLatestUserCodeResponse.data["+ i +"].activityCode"));
			promotionCode.setRestrictAllUser(_ctx.integerValue("FindLatestUserCodeResponse.data["+ i +"].restrictAllUser"));
			promotionCode.setOwnerHid(_ctx.longValue("FindLatestUserCodeResponse.data["+ i +"].ownerHid"));
			promotionCode.setExpireTime(_ctx.stringValue("FindLatestUserCodeResponse.data["+ i +"].expireTime"));
			promotionCode.setRestrictSingleUser(_ctx.integerValue("FindLatestUserCodeResponse.data["+ i +"].restrictSingleUser"));
			promotionCode.setEffectiveTime(_ctx.stringValue("FindLatestUserCodeResponse.data["+ i +"].effectiveTime"));
			promotionCode.setPromotionCode(_ctx.stringValue("FindLatestUserCodeResponse.data["+ i +"].promotionCode"));
			promotionCode.setNiche(_ctx.integerValue("FindLatestUserCodeResponse.data["+ i +"].niche"));
			promotionCode.setSuitableCrow(_ctx.integerValue("FindLatestUserCodeResponse.data["+ i +"].suitableCrow"));
			promotionCode.setId(_ctx.integerValue("FindLatestUserCodeResponse.data["+ i +"].id"));
			promotionCode.setOwnerId(_ctx.longValue("FindLatestUserCodeResponse.data["+ i +"].ownerId"));

			data.add(promotionCode);
		}
		findLatestUserCodeResponse.setData(data);
	 
	 	return findLatestUserCodeResponse;
	}
}