// End-of-unit tests, Level 4. TEST usage: only used by the unit tests.

// ---- u_l4_01 Single passages (Part 7 (10) = 10 questions)
@ut_l4_01_01 p=7 d=3 t=finance u=TEST
# notice | Notice
Westbrook Savings Bank

Our Elm Street branch will be closed for renovations from October 6 to October 20. During this time, customers may visit our Main Street branch, which will extend its hours until 7 P.M. on weekdays. Our ATMs at Elm Street will remain available 24 hours a day. We apologize for any inconvenience.
? What is the purpose of the notice? | reading.purpose | d=2
* To announce a temporary closure
- To introduce a new bank manager
- To advertise a savings account
- To explain an ATM fee
= Chi nhánh Elm Street đóng cửa để sửa chữa trong 2 tuần.
? What will the Main Street branch do? | reading.detail |
* Stay open later on weekdays
- Close for renovations
- Offer free ATM withdrawals
- Open on weekends
= "will extend its hours until 7 P.M. on weekdays".
? What is indicated about the Elm Street ATMs? | reading.not_true | d=4
* Customers can still use them.
- They will be replaced.
- They will be moved to Main Street.
- They are closed at night.
= "will remain available 24 hours a day".
~ renovation, extend

@ut_l4_01_02 p=7 d=3 t=finance u=TEST
# text_message | Text message chain
Ana Silva [9:02 A.M.]: Hi Tom, the client from Brightway wants to move our budget meeting from Thursday to Wednesday.
Tom Reed [9:05 A.M.]: Wednesday morning is fine for me, but I'm at the dentist after lunch.
Ana Silva [9:06 A.M.]: They suggested 10 A.M.
Tom Reed [9:07 A.M.]: Works for me. Should I bring the updated cost figures?
Ana Silva [9:08 A.M.]: Please do. I'll book the small conference room.
? What are the writers mainly discussing? | reading.main_idea | d=2
* Rescheduling a meeting
- Hiring a new accountant
- Choosing a dentist
- Preparing a client contract
= Dời cuộc họp ngân sách sang thứ Tư.
? At 9:07 A.M., what does Mr. Reed mean when he writes, "Works for me"? | reading.implied_meaning | d=4
* He agrees to a proposed time.
- He has finished a report.
- He wants to work from home.
- He will pay for the meeting room.
= Trả lời đề xuất 10 giờ sáng → đồng ý.
? What will Ms. Silva most likely do next? | reading.next_action |
* Reserve a room
- Call the dentist
- Update some figures
- Cancel a meeting
= "I'll book the small conference room".
~ reschedule, figures

@ut_l4_01_03 p=7 d=4 t=finance u=TEST
# email | To: Kenji Mori | From: Clara Novak, Novak Accounting | Date: February 3 | Subject: Your tax documents
Dear Mr. Mori,

Thank you for sending your documents for this year's tax return. —[1]— After reviewing them, I noticed that the receipt for your home office equipment is missing. —[2]— Without it, we cannot include the expense, and your tax refund may be smaller.

Please upload the receipt to our secure Web site by February 15. —[3]— Once we have everything, your return will be ready within ten business days. —[4]—

Best regards,
Clara Novak
? Why did Ms. Novak write to Mr. Mori? | reading.purpose | d=3
* To request a missing document
- To announce a price change
- To confirm a payment
- To offer a job
= Thiếu hóa đơn thiết bị văn phòng tại nhà.
? What could happen if Mr. Mori does not send the item? | reading.inference | d=4
* He might receive less money back.
- He will pay a late fee.
- His account will be closed.
- His appointment will be canceled.
= "your tax refund may be smaller".
? How should Mr. Mori send the item? | reading.detail |
* Through a Web site
- By regular mail
- In person
- By fax
= "Please upload the receipt to our secure Web site".
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "If you have trouble logging in, call our office at 555-0190." | reading.sentence_insertion | d=5
* [3]
- [1]
- [2]
- [4]
= Ngay sau hướng dẫn tải lên trang web → câu về sự cố đăng nhập liền mạch nhất.
~ tax return, refund, upload

// ---- u_l4_02 Vocabulary by meaning: nouns and verbs (Part 5 (4) + Part 7 (7) = 11 questions)

@ut_l4_02_02 p=5 d=3 t=marketing u=TEST
? The company hopes to ___ its share of the European market. | vocab.verb |
* expand
- happen
- arise
- belong
= "expand its share" = mở rộng thị phần (ngoại động từ, có tân ngữ).

@ut_l4_02_04 p=5 d=4 t=marketing u=TEST
? The new advertisement is designed to ___ younger customers. | vocab.verb |
* attract
- consist
- depend
- respond
= "attract customers" = thu hút khách hàng.

@ut_l4_02_06 p=5 d=3 t=marketing u=TEST
? Customer ___ has been very positive since the product launch. | vocab.noun |
* feedback
- advice
- request
- invoice
= "customer feedback" = phản hồi của khách hàng.

@ut_l4_02_09 p=5 d=4 t=marketing u=TEST
? Our main ___ in the region has just lowered its prices. | vocab.noun |
* competitor
- competition
- compensation
- complement
= Đối thủ "has lowered its prices" → chỉ một công ty: "competitor".

@ut_l4_02_11 p=7 d=3 t=marketing u=TEST
# advertisement | Advertisement
Brightway Marketing Workshop
Learn how to reach new customers through social media, e-mail, and online advertising.
Saturday, May 10, 9 A.M.–4 P.M., Harbor Business Center
Fee: $120 (includes lunch and a printed guide)
Register by May 1 and save 20%.
? What is the workshop about? | reading.main_idea |
* Promoting a business
- Managing staff
- Writing reports
- Designing websites
= Tiếp thị qua mạng xã hội, e-mail, quảng cáo.
? What is included in the fee? | reading.detail | d=3
* A meal
- A free laptop
- A hotel room
- Parking
= Bao gồm bữa trưa.
? How can participants pay less? | reading.detail | d=4
* By registering early
- By bringing a friend
- By attending online
- By paying in cash
= Đăng ký trước 1/5 giảm 20%.

@ut_l4_02_12 p=7 d=4 t=retail u=TEST
# letter | Letter
Dear Ms. Grant,

Thank you for contacting us about the coffee machine you purchased from our online store. We are sorry that it arrived with a cracked lid.

We will send you a replacement lid at no cost. It should reach you within five business days. There is no need to return the damaged part.

As a gesture of goodwill, we have also added a $15 credit to your account, which you can use on your next purchase.

Sincerely,
Marta Ruiz
Customer Relations, HomeBrew Supplies
? Why did Ms. Ruiz write the letter? | reading.purpose |
* To respond to a complaint
- To confirm an order
- To advertise a product
- To request a payment
= Trả lời phàn nàn về nắp bị nứt.
? What will Ms. Grant receive? | reading.detail | d=3
* A new part
- A new machine
- A cash refund
- A repair visit
= Nắp thay thế.
? What is Ms. Grant NOT required to do? | reading.not_true | d=4
* Send back the damaged lid
- Wait for a delivery
- Use the credit on a future order
- Check her account
= "There is no need to return the damaged part".
? The word "credit" in paragraph 3 is closest in meaning to | reading.vocab_in_context | | d=4
* amount of money
- trust
- praise
- loan
= "a $15 credit to your account" → khoản tiền.

// ---- u_l4_03 Vocabulary by meaning: adjectives and adverbs (Part 5 (6) + Part 6 (4) = 10 questions)

@ut_l4_03_01 p=5 d=3 t=contracts u=TEST
? The contract is ___ for two years and can be renewed. | vocab.adjective |
* valid
- valuable
- various
- vacant
= "valid for two years" = có hiệu lực.

@ut_l4_03_03 p=5 d=4 t=contracts u=TEST
? The supplier is ___ for any damage that occurs during shipping. | vocab.adjective |
* responsible
- possible
- reliable
- sensible
= "be responsible for" = chịu trách nhiệm.

@ut_l4_03_05 p=5 d=5 t=contracts u=TEST
? The terms of the lease are ___ to those of our previous contract. | vocab.adjective |
* comparable
- compatible
- competent
- complete
= "comparable to" = tương đương với.

@ut_l4_03_07 p=5 d=3 t=contracts u=TEST
? Please read the agreement ___ before you sign it. | vocab.adverb |
* thoroughly
- highly
- nearly
- lately
= "read thoroughly" = đọc kỹ.

@ut_l4_03_08 p=5 d=4 t=finance u=TEST
? Profits rose ___ 15 percent compared with last year. | vocab.adverb |
* approximately
- extremely
- rapidly
- recently
= Đứng trước con số → "approximately" (khoảng).

@ut_l4_03_10 p=5 d=5 t=hr u=TEST
? Ms. Ortiz is ___ regarded as one of the best designers in the industry. | vocab.adverb |
* widely
- broadly
- largely
- vastly
= Cụm cố định "widely regarded as" = được nhiều người coi là.

@ut_l4_03_11 p=6 d=4 t=contracts u=TEST
# letter | Letter
Dear Mr. Patel,

Thank you for renewing your service agreement with CleanAir Systems. Your new contract is valid [[1]] for one year, starting on March 1.

Under this agreement, our technicians will inspect your heating system twice a year. [[2]] Any repairs will be charged at a [[3]] reduced rate.

Please keep this letter with your records. We look forward to serving you again and are [[4]] grateful for your continued business.

Sincerely,
CleanAir Systems
? _ | vocab.adverb |
* initially
- initial
- initiate
- initiation
= Bổ nghĩa cho động từ/tính từ → trạng từ.
? _ | reading.sentence_insertion | d=4
* We will contact you to arrange each visit in advance.
- Heating systems should be replaced every year.
- Our office will move to a new location.
- The price of the contract has doubled.
= Câu nối với lịch kiểm tra.
? _ | vocab.adverb |
* significantly
- significant
- signify
- significance
= Trước tính từ "reduced" → trạng từ.
? _ | vocab.adverb |
* truly
- true
- truth
- truthful
= Trước tính từ "grateful" → trạng từ.
~ renew, inspect

// ---- u_l4_04 Double and triple passages (Part 7 (10) = 10 questions)

@ut_l4_04_01 p=7 d=4 t=shipping u=TEST
# email | To: Orders, Lakeside Office Supply | From: Paul Brennan | Date: April 2 | Subject: Order 4471
Hello,

I placed order 4471 on March 28 for 20 boxes of printer paper and 5 ink cartridges. The paper arrived yesterday, but the ink cartridges were not in the box. The packing slip shows they were included. Could you please send them as soon as possible? We need them for a client presentation on April 6.

Thank you,
Paul Brennan
Office Manager, Carter Design
# email | To: Paul Brennan | From: Rita Gomez, Lakeside Office Supply | Date: April 2 | Subject: RE: Order 4471
Dear Mr. Brennan,

I'm sorry about the missing items. It appears they were packed in a separate box that was sent to an old address on file for your company. I have shipped five new cartridges by overnight delivery to your current address at no charge, so they should arrive tomorrow, April 3. I have also updated your address in our system.

As an apology, I've added a 15% discount to your next order.

Sincerely,
Rita Gomez
Customer Service
? Why did Mr. Brennan write the first e-mail? | reading.purpose | d=3
* To report that some items did not arrive
- To cancel an order
- To ask about a price
- To change a delivery date
= Hộp thiếu hộp mực in.
? What does Mr. Brennan need the items for? | reading.detail |
* A presentation
- A client's office
- A new employee
- A training course
= "We need them for a client presentation on April 6".
? According to Ms. Gomez, what caused the problem? | reading.reason |
* A box was sent to the wrong address.
- The items were out of stock.
- The order number was incorrect.
- A delivery truck broke down.
= Hộp riêng gửi tới địa chỉ cũ.
? What is suggested about the replacement cartridges? | reading.cross_reference | d=5
* They will arrive before Mr. Brennan's deadline.
- They will be more expensive than the originals.
- They must be picked up at a store.
- They were sent by regular mail.
= Đến ngày 3/4, trước buổi thuyết trình ngày 6/4 (nối thông tin hai e-mail).
? What will Mr. Brennan receive on his next order? | reading.detail | d=3
* A discount
- Free paper
- A gift card
- Faster delivery
= "I've added a 15% discount to your next order".
~ packing slip, overnight delivery

@ut_l4_04_02 p=7 d=5 t=shipping u=TEST
# advertisement | Advertisement
FastFreight Shipping — Business Rates
• Standard (5–7 days): $12 per package
• Express (2–3 days): $20 per package
• Overnight: $35 per package
Businesses that send more than 50 packages a month receive a 10% discount on all services.
# email | To: Customer Care, FastFreight | From: Hana Lee, Lee Ceramics | Date: May 10 | Subject: Monthly account
Hello,

My company sends about 80 packages a month, mostly by Express service, since our customers expect their orders within three days. However, my latest invoice shows the full price of $20 for each package. Could you please check our account?

Thank you,
Hana Lee
# email | To: Hana Lee | From: Omar Haddad, FastFreight | Date: May 11 | Subject: RE: Monthly account
Dear Ms. Lee,

You are right. Your account was not marked as a business account after you changed your billing address in April. I have corrected this, and the difference will be refunded to your card within five business days. All future invoices will show the correct rate.

Best regards,
Omar Haddad
? What is the purpose of the advertisement? | reading.purpose | d=3
* To list shipping prices
- To announce a new office
- To recruit delivery drivers
- To explain packing rules
= Bảng giá vận chuyển cho doanh nghiệp.
? Why does Lee Ceramics mostly use Express service? | reading.reason | d=4
* Its customers want fast delivery.
- It is the cheapest option.
- Its packages are very heavy.
- It ships overseas.
= "our customers expect their orders within three days".
? How much should Ms. Lee's company pay for each Express package? | reading.cross_reference | d=5
* $18
- $12
- $20
- $35
= Gửi 80 kiện/tháng (> 50) → giảm 10% cho Express $20 → $18 (nối quảng cáo và e-mail).
? What caused the problem with the invoice? | reading.reason | d=4
* An account setting was changed incorrectly.
- A package was lost.
- A card payment failed.
- The prices were raised in April.
= Tài khoản không được đánh dấu là tài khoản doanh nghiệp sau khi đổi địa chỉ thanh toán.
? What will Mr. Haddad's company do? | reading.next_action |
* Return some money to Ms. Lee
- Send a new invoice by mail
- Visit Lee Ceramics
- Pick up packages for free
= "the difference will be refunded to your card".
~ invoice, billing address, refund
