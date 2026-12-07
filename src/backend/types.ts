export enum EmploymentType {
    FullTime = "FullTime",
    PartTime = "PartTime",
    Contract = "Contract",
    Internship = "Internship",
    Temporary = "Temporary",
}
export enum WorkArrangement {
    Onsite = "Onsite",
    Remote = "Remote",
    Hybrid = "Hybrid",
}
export enum SeniorityLevel {
    Junior = "Junior",
    Mid = "Mid",
    Senior = "Senior",
    Lead = "Lead",
    Manager = "Manager",
    Director = "Director",
    Executive = "Executive",
}
export enum RequisitionStatus {
    Draft = "Draft",
    Open = "Open",
    OnHold = "OnHold",
    Closed = "Closed",
    Cancelled = "Cancelled",
}
export enum PostingStatus {
    Draft = "Draft",
    Published = "Published",
    Closed = "Closed",
    Archived = "Archived",
}
export enum ApplicationStatus {
    New = "New",
    Screening = "Screening",
    Interviewing = "Interviewing",
    OfferExtended = "OfferExtended",
    Hired = "Hired",
    Rejected = "Rejected",
    Withdrawn = "Withdrawn",
}
export enum CandidateSource {
    JobBoard = "JobBoard",
    CareerSite = "CareerSite",
    Referral = "Referral",
    Agency = "Agency",
    Social = "Social",
    Event = "Event",
    Sourcing = "Sourcing",
    Internal = "Internal",
}
export enum InterviewType {
    PhoneScreen = "PhoneScreen",
    Technical = "Technical",
    Behavioral = "Behavioral",
    Panel = "Panel",
    HiringManager = "HiringManager",
    Executive = "Executive",
}
export enum InterviewMode {
    Phone = "Phone",
    Video = "Video",
    Onsite = "Onsite",
}
export enum InterviewOutcome {
    Pending = "Pending",
    Pass = "Pass",
    Fail = "Fail",
    NoShow = "NoShow",
}
export enum FeedbackRecommendation {
    StrongHire = "StrongHire",
    Hire = "Hire",
    Mixed = "Mixed",
    NoHire = "NoHire",
    StrongNoHire = "StrongNoHire",
}
export enum AssessmentType {
    CodingTest = "CodingTest",
    CaseStudy = "CaseStudy",
    Personality = "Personality",
    Aptitude = "Aptitude",
    Language = "Language",
}
export enum AssessmentStatus {
    Assigned = "Assigned",
    InProgress = "InProgress",
    Completed = "Completed",
    Expired = "Expired",
}
export enum OfferStatus {
    Draft = "Draft",
    Sent = "Sent",
    Accepted = "Accepted",
    Declined = "Declined",
    Expired = "Expired",
    Withdrawn = "Withdrawn",
}
export enum ApprovalStatus {
    Pending = "Pending",
    Approved = "Approved",
    Rejected = "Rejected",
}
export enum BackgroundCheckType {
    Criminal = "Criminal",
    EmploymentVerification = "EmploymentVerification",
    EducationVerification = "EducationVerification",
    Credit = "Credit",
    DrugScreen = "DrugScreen",
}
export enum BackgroundCheckStatus {
    Requested = "Requested",
    InProgress = "InProgress",
    Clear = "Clear",
    Consider = "Consider",
    AdverseAction = "AdverseAction",
    Failed = "Failed",
}
export enum ChannelType {
    JobBoard = "JobBoard",
    SocialNetwork = "SocialNetwork",
    Agency = "Agency",
    University = "University",
    Event = "Event",
    InternalPortal = "InternalPortal",
}
export enum WorkAuthorizationStatus {
    Authorized = "Authorized",
    RequiresSponsorship = "RequiresSponsorship",
    NotAuthorized = "NotAuthorized",
    Limited = "Limited",
}
export enum DegreeType {
    HighSchool = "HighSchool",
    Associate = "Associate",
    Bachelor = "Bachelor",
    Master = "Master",
    Doctorate = "Doctorate",
    Bootcamp = "Bootcamp",
    Certificate = "Certificate",
}
export enum SkillCategory {
    Programming = "Programming",
    Data = "Data",
    Design = "Design",
    Product = "Product",
    Marketing = "Marketing",
    Sales = "Sales",
    Operations = "Operations",
    Finance = "Finance",
    HR = "HR",
    Legal = "Legal",
}
export enum ContractType {
    Permanent = "Permanent",
    FixedTerm = "FixedTerm",
    Contractor = "Contractor",
}
export enum CommunicationChannel {
    Email = "Email",
    Phone = "Phone",
    SMS = "SMS",
    InApp = "InApp",
    Video = "Video",
}
export enum CommunicationDirection {
    Inbound = "Inbound",
    Outbound = "Outbound",
}
export enum RelocationPreference {
    TRUE = "TRUE",
    FALSE = "FALSE",
    Negotiable = "Negotiable",
}
export enum AgencyType {
    Contingency = "Contingency",
    Retained = "Retained",
    RPO = "RPO",
}
export enum PipelineStage {
    Sourcing = "Sourcing",
    Applied = "Applied",
    Screening = "Screening",
    Interview = "Interview",
    Decision = "Decision",
    Offer = "Offer",
    Hired = "Hired",
    Rejected = "Rejected",
}

export interface Organization {
    id: string;
    name: string
    legalName: string
    website: string
    headquarters: string
}

export interface Department {
    id: string;
    name: string
    code: string
}

export interface Recruiter {
    id: string;
    firstName: string
    lastName: string
    email: string
    phone: string
    Seniority:  SeniorityLevel
}

export interface HiringManager {
    id: string;
    firstName: string
    lastName: string
    title: string
    email: string
    phone: string
}

export interface Employee {
    id: string;
    firstName: string
    lastName: string
    title: string
    email: string
}

export interface Agency {
    id: string;
    name: string
    website: string
    AgencyType:  AgencyType
}

export interface AgencyRecruiter {
    id: string;
    firstName: string
    lastName: string
    email: string
    phone: string
}

export interface VendorAgreement {
    id: string;
    agreementNumber: string
    activePeriod: string
    termsUrl: string
}

export interface SourcingChannel {
    id: string;
    name: string
    ChannelType:  ChannelType
}

export interface JobRequisition {
    id: string;
    requisitionNumber: string
    title: string
    description: string
    headcount: number
    location: string
    compensation: string
    targetStartDate: string
    EmploymentType:  EmploymentType
    WorkArrangement:  WorkArrangement
    Seniority:  SeniorityLevel
    Status:  RequisitionStatus
}

export interface JobPosting {
    id: string;
    postingId: string
    title: string
    description: string
    externalUrl: string
    postedDate: string
    closedDate: string
    Status:  PostingStatus
}

export interface Candidate {
    id: string;
    firstName: string
    lastName: string
    email: string
    phone: string
    location: string
    linkedin: string
    WorkAuthorization:  WorkAuthorizationStatus
    RelocationPreference:  RelocationPreference
}

export interface Resume {
    id: string;
    fileUrl: string
    summary: string
    lastUpdated: string
}

export interface WorkExperience {
    id: string;
    companyName: string
    jobTitle: string
    startDate: string
    endDate: string
    description: string
    EmploymentType:  EmploymentType
}

export interface Education {
    id: string;
    schoolName: string
    fieldOfStudy: string
    graduationDate: string
    Degree:  DegreeType
}

export interface Certification {
    id: string;
    name: string
    issuedBy: string
    issueDate: string
    expirationDate: string
}

export interface Skill {
    id: string;
    name: string
    Category:  SkillCategory
}

export interface Application {
    id: string;
    applicationNumber: string
    submittedDate: string
    Status:  ApplicationStatus
    Source:  CandidateSource
    CurrentStage:  PipelineStage
}

export interface ApplicationStageHistory {
    id: string;
    changedAt: string
    notes: string
    Stage:  PipelineStage
}

export interface Interview {
    id: string;
    interviewDate: string
    duration: string
    InterviewType:  InterviewType
    Mode:  InterviewMode
    Outcome:  InterviewOutcome
}

export interface InterviewFeedback {
    id: string;
    rating: number
    comments: string
    submittedAt: string
    Recommendation:  FeedbackRecommendation
}

export interface Assessment {
    id: string;
    score: number
    takenAt: string
    AssessmentType:  AssessmentType
    Status:  AssessmentStatus
}

export interface Offer {
    id: string;
    offerNumber: string
    baseSalary: string
    bonusTarget: string
    equityGrant: string
    startDate: string
    expirationDate: string
    Status:  OfferStatus
    ContractType:  ContractType
}

export interface OfferApproval {
    id: string;
    decidedAt: string
    Status:  ApprovalStatus
}

export interface BackgroundCheck {
    id: string;
    requestedAt: string
    completedAt: string
    reportUrl: string
    CheckType:  BackgroundCheckType
    Status:  BackgroundCheckStatus
}

export interface Referral {
    id: string;
    referralCode: string
    relationship: string
    bonusEligible: boolean
}

export interface Communication {
    id: string;
    subject: string
    message: string
    sentAt: string
    Channel:  CommunicationChannel
    Direction:  CommunicationDirection
}

export interface Employment {
    id: string;
    employeeNumber: string
    jobTitle: string
    startDate: string
    endDate: string
    EmploymentType:  EmploymentType
}

export interface OnboardingTask {
    id: string;
    taskName: string
    dueDate: string
    completed: boolean
}

