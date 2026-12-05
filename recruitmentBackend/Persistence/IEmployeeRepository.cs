using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IEmployeeRepository
{
    Task<Employee?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Employee>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Employee employee, CancellationToken cancellationToken);
    Task UpdateAsync(Employee employee, CancellationToken cancellationToken);
    Task DeleteAsync(Employee employee, CancellationToken cancellationToken);

    Task AddToInterviewFeedbacksAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromInterviewFeedbacksAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToReferralsMadeAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromReferralsMadeAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToOfferApprovalsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromOfferApprovalsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
