// Part 7 batch 2 (k): single passages 76-90. Passage lines must not start with a directive character.
@p7_k_001 p=7 d=2 t=office
# notice | Printer Moved
Printer Moved

The color printer on the fourth floor has been moved from the copy room to the area next to the kitchen. This change was made to give more space for storing paper and supplies.

If you have trouble connecting to the printer, please contact the IT help desk.
tr: Máy in đã chuyển: Máy in màu tầng bốn được chuyển từ phòng photocopy sang khu cạnh bếp để có thêm chỗ chứa giấy và vật tư. Nếu gặp khó khăn khi kết nối máy in, vui lòng liên hệ bộ phận hỗ trợ IT.
? Where is the printer now? | reading.location |
* Next to the kitchen
- In the copy room
- On the fifth floor
- In the IT office
= Khu cạnh bếp.
? Why was the printer moved? | reading.reason |
* To make room for supplies
- Because it was broken
- To be closer to IT
- Because the copy room is closing
= Thêm chỗ chứa giấy và vật tư.
~ supplies, connect

@p7_k_002 p=7 d=3 t=retail
# coupon | Coupon
Home & Garden Depot

$20 OFF any purchase of $100 or more

Valid in stores and online (use code SPRING20)
Expires: May 31

Excludes gift cards and large appliances. Limit one coupon per customer. Cannot be combined with other discounts.
tr: Home & Garden Depot — Giảm 20 đô cho đơn từ 100 đô trở lên. Áp dụng tại cửa hàng và online (mã SPRING20). Hết hạn 31/5. Không áp dụng cho thẻ quà tặng và thiết bị gia dụng lớn. Mỗi khách một phiếu. Không dùng chung giảm giá khác.
? What is required to use the coupon? | reading.detail | d=2
* Spending at least $100
- Buying a large appliance
- Shopping online only
- Joining a club
= Đơn từ 100 đô.
? What can the coupon NOT be used for? | reading.not_true | d=3
* Gift cards
- Garden tools
- Online orders
- Furniture
= Không áp dụng thẻ quà tặng.
? How much would a customer pay for a $130 order of plants using the coupon? | reading.inference | d=4
* $110
- $130
- $100
- $150
= 130 − 20 = 110.
~ exclude, combine

@p7_k_003 p=7 d=3 t=travel
# email | To: Tour Participants | From: Andes Adventure Tours | Date: September 12 | Subject: Your Machu Picchu tour
Dear travelers,

We are excited to welcome you on our five-day tour to Machu Picchu, starting October 3 in Cusco.

Please note the following:
• Your hotel in Cusco is the Plaza Inn. Check-in is after 2 P.M.
• A welcome dinner will be held at the hotel at 7 P.M. on October 3.
• Bring comfortable hiking shoes, a rain jacket, and sunscreen.
• Cusco is at a high altitude. We recommend resting on your first day.

Your passport is required to enter Machu Picchu, so please keep it with you.

We look forward to meeting you!
Andes Adventure Tours
tr: Gửi du khách: Tour năm ngày đến Machu Picchu bắt đầu 3/10 ở Cusco. Khách sạn ở Cusco là Plaza Inn, nhận phòng sau 14:00. Bữa tối chào mừng ở khách sạn lúc 19:00 ngày 3/10. Mang giày đi bộ thoải mái, áo mưa và kem chống nắng. Cusco ở độ cao lớn, nên nghỉ ngơi ngày đầu. Cần hộ chiếu để vào Machu Picchu, hãy mang theo.
? What will happen on the evening of October 3? | reading.detail | d=2
* A welcome dinner
- A hike
- A trip to Machu Picchu
- A hotel check-out
= Bữa tối chào mừng.
? Why are travelers advised to rest on their first day? | reading.reason |
* Because of the high altitude
- Because the hotel is far away
- Because the tour starts late
- Because of rainy weather
= Cusco ở độ cao lớn.
? What must travelers bring to Machu Picchu? | reading.detail |
* Their passport
- A printed ticket
- A hotel key
- A guidebook
= Hộ chiếu.
~ altitude, sunscreen

@p7_k_004 p=7 d=4 t=hr
# article | Company Adds Four-Day Workweek Trial
Company Adds Four-Day Workweek Trial

PORTLAND — Software company Brightpath announced that it will test a four-day workweek for six months starting in February. Employees will work four ten-hour days instead of five eight-hour days, keeping the same total hours and pay.

The company decided to try the schedule after an employee survey showed that 80 percent of staff were interested. — [1] — Managers will track productivity and customer satisfaction during the trial. — [2] —

"If the results are positive, we will make it permanent," said CEO Laura Diaz. — [3] — Customer support will remain available five days a week, with staff taking turns covering Fridays. — [4] —
tr: Công ty phần mềm Brightpath thông báo sẽ thử tuần làm việc bốn ngày trong sáu tháng từ tháng Hai. Nhân viên làm bốn ngày mười giờ thay vì năm ngày tám giờ, giữ nguyên tổng giờ và lương. Công ty quyết định thử sau khi khảo sát cho thấy 80% nhân viên quan tâm. Quản lý sẽ theo dõi năng suất và mức độ hài lòng của khách hàng. CEO Laura Diaz: "Nếu kết quả tích cực, chúng tôi sẽ áp dụng lâu dài." Bộ phận hỗ trợ khách hàng vẫn làm năm ngày một tuần, nhân viên thay phiên trực thứ Sáu.
? What is the article mainly about? | reading.main_idea | d=2
* A test of a new work schedule
- A salary increase
- A new software product
- A change in leadership
= Thử tuần làm việc bốn ngày.
? What is true about the new schedule? | reading.detail | d=4
* Total working hours will not change.
- Employees will earn less.
- Employees will work eight hours a day.
- It will start in June.
= Giữ nguyên tổng giờ và lương.
? How will customer support work on Fridays? | reading.detail |
* Staff will take turns working.
- It will be closed.
- It will be handled by a partner company.
- It will be available online only.
= Thay phiên trực thứ Sáu.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "These results will be shared with all employees at the end of the trial." | reading.sentence_insertion | d=5
* [2]
- [1]
- [3]
- [4]
= Đi sau câu về theo dõi năng suất → [2].
~ productivity, permanent

@p7_k_005 p=7 d=3 t=finance
# notice | Notice of Fee Change
Notice of Fee Change — Riverbank Savings

Effective July 1, the monthly maintenance fee for Standard Checking accounts will increase from $5 to $7.

You can avoid this fee by doing one of the following each month:
• Keep a minimum balance of $1,000
• Receive at least one direct deposit, such as your salary
• Make 10 or more debit card purchases

Customers aged 65 and older and students under 25 are not charged this fee. For questions, visit any branch or call 1-800-555-0110.
tr: Thông báo thay đổi phí — Riverbank Savings: Từ 1/7, phí duy trì hằng tháng tài khoản thanh toán Standard tăng từ 5 lên 7 đô. Có thể tránh phí bằng một trong các cách mỗi tháng: giữ số dư tối thiểu 1.000 đô; nhận ít nhất một khoản chuyển thẳng như lương; thực hiện từ 10 giao dịch thẻ ghi nợ. Khách từ 65 tuổi và sinh viên dưới 25 tuổi không bị tính phí.
? What is the notice about? | reading.main_idea | d=2
* An increase in an account fee
- A new type of account
- A branch closing
- A change in interest rates
= Tăng phí duy trì tài khoản.
? How can customers avoid the fee? | reading.detail |
* By making 10 card purchases a month
- By visiting a branch
- By opening a savings account
- By paying online
= Từ 10 giao dịch thẻ.
? Who does NOT have to pay the fee? | reading.detail | d=4
* A 20-year-old student
- A 40-year-old worker
- A 30-year-old business owner
- A customer with $500 balance
= Sinh viên dưới 25.
~ maintenance fee, direct deposit

@p7_k_006 p=7 d=4 t=technology
# text_message | Text message chain
Paul Grant [9:15 A.M.]: Hi Mia. The online store is showing an error when customers try to pay.
Mia Cho [9:17 A.M.]: I saw that. The payment company is having problems with its servers.
Paul Grant [9:18 A.M.]: Do they know when it'll be fixed?
Mia Cho [9:20 A.M.]: They said within two hours. Should we post a message on the Web site?
Paul Grant [9:21 A.M.]: Definitely. And let's offer free shipping today to make up for it.
Mia Cho [9:23 A.M.]: Good idea. I'll update the home page now.
tr: Paul: Chào Mia. Cửa hàng trực tuyến báo lỗi khi khách thanh toán. — Mia: Tôi thấy rồi. Công ty thanh toán đang gặp sự cố máy chủ. — Paul: Họ có biết khi nào sửa xong không? — Mia: Họ nói trong vòng hai tiếng. Mình có nên đăng thông báo trên web không? — Paul: Chắc chắn rồi. Và hôm nay miễn phí vận chuyển để bù lại. — Mia: Ý hay. Tôi sẽ cập nhật trang chủ ngay.
? What is causing the problem? | reading.reason | d=3
* Another company's servers
- A mistake in prices
- A power outage
- Too many customers
= Máy chủ công ty thanh toán.
? At 9:21 A.M., what does Mr. Grant mean when he writes, "Definitely"? | reading.implied_meaning | d=5
* He agrees that customers should be informed.
- He is sure the problem will be fixed.
- He wants to change payment companies.
- He will call the payment company.
= Đồng ý đăng thông báo.
? What will Ms. Cho do next? | reading.next_action |
* Update the Web site
- Call customers
- Fix the servers
- Ship orders for free
= Cập nhật trang chủ.
~ server, make up for

@p7_k_007 p=7 d=3 t=events
# invitation | Invitation
The Hamilton Art Gallery
invites you to the opening of

"Colors of the Coast"
New paintings by Elena Rossi

Friday, November 7
6:00 P.M.–9:00 P.M.

Meet the artist and enjoy light refreshments. Ms. Rossi will give a short talk about her work at 7:00 P.M.

The exhibition will run until January 15. Gallery members may attend a private preview on November 6. Please reply by November 1.
tr: Phòng tranh Hamilton mời bạn dự khai mạc triển lãm "Sắc màu Bờ biển" — tranh mới của Elena Rossi, thứ Sáu 7/11, 18:00–21:00. Gặp họa sĩ và dùng đồ ăn nhẹ. Bà Rossi sẽ nói ngắn về tác phẩm lúc 19:00. Triển lãm kéo dài đến 15/1. Hội viên phòng tranh được xem trước riêng ngày 6/11. Vui lòng hồi đáp trước 1/11.
? What is being celebrated? | reading.main_idea | d=2
* The opening of an art exhibition
- A gallery's anniversary
- An artist's retirement
- A new art school
= Khai mạc triển lãm.
? What will happen at 7:00 P.M.? | reading.detail |
* The artist will speak.
- Refreshments will be served.
- The gallery will close.
- Paintings will be sold.
= Bà Rossi nói về tác phẩm.
? What is indicated about gallery members? | reading.inference | d=4
* They can see the exhibit early.
- They receive free paintings.
- They must pay to attend.
- They will meet the artist on January 15.
= Xem trước ngày 6/11.
~ exhibition, preview

@p7_k_008 p=7 d=4 t=manufacturing
# email | To: Plant Supervisors | From: Robert Lee, Operations Manager | Date: February 3 | Subject: Energy-saving measures
Dear supervisors,

As part of our goal to reduce energy costs by 15 percent this year, please make sure your teams follow these measures:

• Turn off machines that will not be used for more than 30 minutes.
• Keep warehouse doors closed when not loading or unloading.
• Report any air leaks in the compressed air system immediately.

Last year, similar steps at our Dayton plant saved more than $200,000. I will share monthly energy reports with each of you so you can see your team's progress. The team with the largest reduction by June will receive a celebration lunch.

Best,
Robert Lee
tr: Gửi các giám sát viên: Để giảm 15% chi phí năng lượng năm nay, đảm bảo nhóm tuân thủ: tắt máy không dùng quá 30 phút; đóng cửa kho khi không bốc dỡ hàng; báo ngay rò rỉ khí ở hệ thống khí nén. Năm ngoái các bước tương tự ở nhà máy Dayton tiết kiệm hơn 200.000 đô. Tôi sẽ gửi báo cáo năng lượng hằng tháng. Nhóm giảm nhiều nhất trước tháng Sáu sẽ được đãi bữa trưa.
? What is the purpose of the e-mail? | reading.purpose | d=2
* To explain ways to save energy
- To announce a new plant
- To report an accident
- To schedule repairs
= Cách tiết kiệm năng lượng.
? What is indicated about the Dayton plant? | reading.inference | d=4
* It saved money with similar steps.
- It will close soon.
- It has the largest team.
- It uses no compressed air.
= Tiết kiệm hơn 200.000 đô.
? What will the winning team receive? | reading.detail |
* A lunch
- A cash bonus
- An extra day off
- New machines
= Bữa trưa ăn mừng.
~ reduce, compressed air

@p7_k_009 p=7 d=3 t=dining
# advertisement | Bella Cucina Cooking Classes
Bella Cucina Cooking Classes

Learn to cook authentic Italian dishes with Chef Marco Bianchi!

• Pasta Making — Tuesdays, 6–8 P.M.
• Italian Desserts — Thursdays, 6–8 P.M.
• Weekend Pizza Workshop — Saturdays, 10 A.M.–1 P.M.

Each class costs $60 and includes all ingredients. You'll enjoy eating what you make at the end of class! Classes are limited to 12 students.

Gift certificates are available — the perfect present for food lovers.
tr: Lớp nấu ăn Bella Cucina: học nấu món Ý chính gốc với đầu bếp Marco Bianchi. Làm mì — thứ Ba 18:00–20:00; Tráng miệng Ý — thứ Năm 18:00–20:00; Workshop pizza cuối tuần — thứ Bảy 10:00–13:00. Mỗi lớp 60 đô, gồm nguyên liệu. Cuối lớp được thưởng thức món mình làm. Mỗi lớp tối đa 12 học viên. Có phiếu quà tặng.
? What is included in the class fee? | reading.detail | d=2
* Ingredients
- A cookbook
- An apron
- Wine
= Gồm nguyên liệu.
? When is the pizza class held? | reading.detail |
* On Saturday mornings
- On Tuesday evenings
- On Thursday evenings
- On Sunday afternoons
= Thứ Bảy 10:00–13:00.
? What is suggested about the classes? | reading.inference | d=4
* They are kept small.
- They are taught online.
- They are free for children.
- They last all day.
= Tối đa 12 học viên.
~ authentic, certificate

@p7_k_010 p=7 d=4 t=contracts
# letter | Letter from Bright Office Supplies
Bright Office Supplies
55 Commerce Drive, Atlanta

May 12

Ms. Karen Fox
Office Manager, Fox & Lee Law Firm
Atlanta

Dear Ms. Fox,

Thank you for your order of 50 boxes of copy paper on May 8. Unfortunately, because of a shortage at our paper supplier, we can only deliver 30 boxes this week. The remaining 20 boxes will be delivered by May 22.

We will not charge you for the remaining boxes until they are delivered. To apologize for the inconvenience, we will also include a free box of pens with your next order.

If you would prefer to cancel the remaining part of your order, please call us at 555-0170.

Sincerely,
Tom Avery
Customer Service Manager
tr: Thư từ Bright Office Supplies gửi chị Karen Fox: Cảm ơn đơn 50 thùng giấy photocopy ngày 8/5. Do nhà cung cấp giấy thiếu hàng, tuần này chỉ giao được 30 thùng; 20 thùng còn lại giao trước 22/5. Chúng tôi chưa tính tiền số thùng còn lại cho đến khi giao. Để xin lỗi, đơn tiếp theo sẽ kèm một hộp bút miễn phí. Nếu muốn hủy phần còn lại, gọi 555-0170.
? Why was the letter sent? | reading.purpose | d=2
* To explain a partial delivery
- To confirm a new price
- To request payment
- To advertise pens
= Giải thích giao một phần.
? What will Ms. Fox receive with her next order? | reading.detail |
* Free pens
- A discount
- Extra paper
- Free delivery
= Hộp bút miễn phí.
? What is true about the remaining boxes? | reading.inference | d=4
* Payment for them will be delayed.
- They have been canceled.
- They cost more.
- They will arrive on May 8.
= Chưa tính tiền đến khi giao.
~ shortage, remaining

@p7_k_011 p=7 d=3 t=health
# web_page | Sunrise Dental — New Patients
Sunrise Dental — New Patients

We are happy to welcome new patients of all ages. Your first visit includes a full exam, X-rays, and a cleaning.

Before your appointment:
• Complete the new patient form on our Web site.
• Bring your insurance card and a photo ID.
• Arrive 15 minutes early.

We accept most insurance plans. Patients without insurance can join our Smile Club for $199 per year, which includes two cleanings and 20 percent off other treatments.

Office hours: Monday–Friday 8 A.M.–6 P.M., Saturday 9 A.M.–1 P.M.
tr: Nha khoa Sunrise — bệnh nhân mới: chào đón mọi lứa tuổi. Lần khám đầu gồm khám tổng quát, chụp X-quang và làm sạch răng. Trước buổi hẹn: điền phiếu bệnh nhân mới trên web; mang thẻ bảo hiểm và giấy tờ có ảnh; đến sớm 15 phút. Nhận hầu hết các gói bảo hiểm. Bệnh nhân không có bảo hiểm có thể tham gia Smile Club 199 đô/năm, gồm hai lần làm sạch và giảm 20% các điều trị khác. Giờ làm: thứ Hai–thứ Sáu 8:00–18:00, thứ Bảy 9:00–13:00.
? What is included in the first visit? | reading.detail | d=2
* X-rays
- Teeth whitening
- A free toothbrush
- A follow-up appointment
= Khám, X-quang, làm sạch.
? What should new patients do before their visit? | reading.detail |
* Complete a form online
- Call their insurance company
- Pay a deposit
- Join the Smile Club
= Điền phiếu trên web.
? Who is the Smile Club for? | reading.inference | d=4
* Patients without insurance
- Children under 12
- Patients who visit on Saturdays
- Dental staff
= Bệnh nhân không có bảo hiểm.
~ exam, treatment

@p7_k_012 p=7 d=4 t=shipping
# memo | MEMO | To: Warehouse Staff | From: Gary Hunt | Re: Holiday season schedule
MEMO

To: Warehouse Staff
From: Gary Hunt, Warehouse Manager
Re: Holiday season schedule

Because order volume increases greatly in November and December, the warehouse will operate seven days a week starting November 10. — [1] — Weekend shifts will be paid at one and a half times the normal rate.

We will also hire 25 temporary workers. — [2] — Experienced staff may be asked to help train them during their first week.

Please submit your availability for weekend shifts to your supervisor by October 31. — [3] — Thank you for your hard work during our busiest time of year. — [4] —
tr: Bản ghi nhớ từ quản lý kho Gary Hunt: Do lượng đơn tăng mạnh tháng 11 và 12, kho hoạt động bảy ngày một tuần từ 10/11. Ca cuối tuần được trả 1,5 lần mức thường. Chúng tôi sẽ thuê 25 công nhân thời vụ; nhân viên giàu kinh nghiệm có thể được nhờ hướng dẫn họ tuần đầu. Vui lòng gửi lịch rảnh cuối tuần cho giám sát trước 31/10. Cảm ơn vì sự chăm chỉ trong thời gian bận nhất năm.
? Why will the warehouse operate seven days a week? | reading.reason | d=2
* More orders are expected.
- A new warehouse is opening.
- Workers requested more hours.
- Machines are being repaired.
= Lượng đơn tăng mạnh.
? What is said about weekend shifts? | reading.detail |
* They pay more than usual.
- They are optional for temporary workers only.
- They start on October 31.
- They are shorter than weekday shifts.
= Trả 1,5 lần.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "They will start on November 3, a week before the new schedule begins." | reading.sentence_insertion | d=5
* [2]
- [1]
- [3]
- [4]
= "They" = 25 công nhân thời vụ → [2].
~ volume, temporary

@p7_k_013 p=7 d=3 t=housing
# advertisement | Office Space for Lease
Office Space for Lease — Downtown Business Center

Modern office suites from 500 to 2,000 square feet available now.

• 24-hour security and keycard access
• Shared conference rooms and kitchen
• High-speed Internet included
• Parking garage on site ($100 per space per month)

Flexible lease terms from 6 months. First month free for leases of two years or more.

Contact Sarah at Prime Realty, 555-0155, to schedule a tour.
tr: Cho thuê văn phòng — Trung tâm Thương mại Trung tâm thành phố. Văn phòng hiện đại từ 500 đến 2.000 feet vuông có sẵn. An ninh 24 giờ, ra vào bằng thẻ; phòng họp và bếp dùng chung; Internet tốc độ cao miễn phí; bãi đỗ xe tại chỗ (100 đô/chỗ/tháng). Hợp đồng linh hoạt từ 6 tháng. Miễn tháng đầu cho hợp đồng từ hai năm. Liên hệ Sarah ở Prime Realty, 555-0155 để xem.
? What is included with the office space? | reading.detail | d=2
* Internet service
- Parking
- Furniture
- Cleaning
= Internet tốc độ cao.
? How can a tenant get a free month? | reading.detail |
* By signing a lease of at least two years
- By renting 2,000 square feet
- By paying in advance
- By touring this week
= Hợp đồng từ hai năm.
? What is the shortest lease available? | reading.detail | d=4
* Six months
- One month
- One year
- Two years
= Từ 6 tháng.
~ suite, lease

@p7_k_014 p=7 d=4 t=marketing
# article | Sneaker Brand Turns to Local Artists
Sneaker Brand Turns to Local Artists

Footwear company StrideOn has launched a limited series of sneakers designed by artists from five cities. Each design reflects the culture of the artist's hometown, and only 1,000 pairs of each will be made.

The company says the idea came from customers who wanted more unique products. The first designs sold out online within hours.

StrideOn will donate 10 percent of profits from the series to art programs in the five cities. A second series featuring artists from Asia is planned for next year.
tr: Hãng giày StrideOn ra mắt dòng giày giới hạn do nghệ sĩ từ năm thành phố thiết kế. Mỗi thiết kế phản ánh văn hóa quê hương của nghệ sĩ, mỗi mẫu chỉ làm 1.000 đôi. Ý tưởng đến từ khách hàng muốn sản phẩm độc đáo hơn. Những thiết kế đầu tiên bán hết online trong vài giờ. StrideOn sẽ quyên góp 10% lợi nhuận cho các chương trình nghệ thuật ở năm thành phố. Dòng thứ hai với nghệ sĩ châu Á dự kiến năm sau.
? What is the article mainly about? | reading.main_idea | d=2
* A special product line
- A new shoe factory
- An art competition
- A store opening
= Dòng giày giới hạn do nghệ sĩ thiết kế.
? What does the article suggest about the first designs? | reading.inference | d=4
* They were very popular.
- They were sold only in stores.
- They were designed in Asia.
- They were expensive to make.
= Bán hết trong vài giờ.
? What will StrideOn do with some of the profits? | reading.detail |
* Support art programs
- Open new stores
- Hire more artists
- Lower prices
= Quyên góp cho chương trình nghệ thuật.
~ limited, donate

@p7_k_015 p=7 d=5 t=office
# schedule | Training Room Bookings — Week of March 10
Training Room Bookings — Week of March 10

Monday — 9:00–12:00: New Employee Orientation (HR)
Tuesday — 13:00–16:00: Excel Advanced (IT)
Wednesday — 9:00–11:00: Sales Team Meeting
Thursday — Available all day
Friday — 10:00–15:00: Leadership Workshop (HR)

To book the room, submit a request through the facilities portal at least two days in advance. The room holds up to 30 people and has a projector and video conference system. Food is not permitted, but drinks with lids are allowed.
tr: Lịch đặt phòng đào tạo tuần 10/3: thứ Hai 9:00–12:00 định hướng nhân viên mới (nhân sự); thứ Ba 13:00–16:00 Excel nâng cao (IT); thứ Tư 9:00–11:00 họp nhóm bán hàng; thứ Năm trống cả ngày; thứ Sáu 10:00–15:00 hội thảo lãnh đạo (nhân sự). Để đặt phòng, gửi yêu cầu qua cổng cơ sở vật chất trước ít nhất hai ngày. Phòng chứa tối đa 30 người, có máy chiếu và hệ thống họp video. Không được mang đồ ăn, nhưng được mang đồ uống có nắp.
? Which department has booked the room most often this week? | reading.inference | d=4
* Human Resources
- IT
- Sales
- Facilities
= Nhân sự đặt thứ Hai và thứ Sáu.
? What is allowed in the room? | reading.detail |
* Drinks with lids
- Snacks
- Up to 40 people
- Lunch
= Đồ uống có nắp.
? An employee wants to hold an all-day training on Thursday. By when must the request be submitted? | reading.inference | d=5
* By Tuesday
- By Monday of the previous week
- By Wednesday
- On Thursday morning
= Trước ít nhất hai ngày → thứ Ba.
~ facilities, portal
